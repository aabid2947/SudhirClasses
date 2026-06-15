import 'package:flutter/material.dart';
import '../../data/mock_data.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';

class TimetableScreen extends StatefulWidget {
  /// When embedded as a bottom-nav tab there is no back button / app bar inset.
  final bool embedded;
  const TimetableScreen({super.key, this.embedded = false});

  @override
  State<TimetableScreen> createState() => _TimetableScreenState();
}

class _TimetableScreenState extends State<TimetableScreen> {
  static const _days = ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat'];
  int _day = 2; // Wednesday-ish demo day

  @override
  Widget build(BuildContext context) {
    final slots = Mock.timetable();
    final content = Column(
      crossAxisAlignment: CrossAxisAlignment.start,
      children: [
        SizedBox(
          height: 86,
          child: ListView.separated(
            scrollDirection: Axis.horizontal,
            padding: const EdgeInsets.symmetric(horizontal: 20),
            itemCount: _days.length,
            separatorBuilder: (_, __) => const SizedBox(width: 10),
            itemBuilder: (_, i) {
              final sel = i == _day;
              return GestureDetector(
                onTap: () => setState(() => _day = i),
                child: AnimatedContainer(
                  duration: const Duration(milliseconds: 200),
                  width: 58,
                  decoration: BoxDecoration(
                    gradient: sel ? const LinearGradient(colors: AppColors.heroGradient) : null,
                    color: sel ? null : AppColors.surface,
                    borderRadius: BorderRadius.circular(18),
                    boxShadow: sel ? kCardShadow : null,
                    border: Border.all(color: sel ? Colors.transparent : AppColors.line),
                  ),
                  child: Column(
                    mainAxisAlignment: MainAxisAlignment.center,
                    children: [
                      Text('${15 + i}',
                          style: TextStyle(
                              color: sel ? Colors.white : AppColors.ink,
                              fontWeight: FontWeight.w800,
                              fontSize: 18)),
                      const SizedBox(height: 2),
                      Text(_days[i],
                          style: TextStyle(
                              color: sel ? Colors.white70 : AppColors.inkSoft, fontSize: 11.5)),
                    ],
                  ),
                ),
              );
            },
          ),
        ),
        const SizedBox(height: 8),
        Expanded(
          child: ListView.builder(
            padding: const EdgeInsets.fromLTRB(20, 8, 20, 28),
            itemCount: slots.length,
            itemBuilder: (_, i) {
              final s = slots[i];
              return IntrinsicHeight(
                child: Row(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    SizedBox(
                      width: 58,
                      child: Column(
                        children: [
                          Text(s.time.split('–').first.trim(),
                              style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 12.5)),
                          const SizedBox(height: 4),
                          Expanded(
                            child: Container(
                              width: 2,
                              color: AppColors.line,
                              margin: const EdgeInsets.symmetric(vertical: 2),
                            ),
                          ),
                        ],
                      ),
                    ),
                    const SizedBox(width: 4),
                    Expanded(
                      child: Padding(
                        padding: const EdgeInsets.only(bottom: 14),
                        child: SoftCard(
                          child: Row(
                            children: [
                              Container(
                                width: 4,
                                height: 40,
                                decoration:
                                    BoxDecoration(color: s.color, borderRadius: BorderRadius.circular(4)),
                              ),
                              const SizedBox(width: 14),
                              Expanded(
                                child: Column(
                                  crossAxisAlignment: CrossAxisAlignment.start,
                                  children: [
                                    Text(s.subject,
                                        style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 14.5)),
                                    const SizedBox(height: 3),
                                    Text('${s.teacher} · ${s.room}',
                                        style: const TextStyle(color: AppColors.inkSoft, fontSize: 12.5)),
                                  ],
                                ),
                              ),
                              Text(s.time.split('–').last.trim(),
                                  style: const TextStyle(color: AppColors.inkSoft, fontSize: 12)),
                            ],
                          ),
                        ),
                      ),
                    ),
                  ],
                ),
              );
            },
          ),
        ),
      ],
    );

    if (widget.embedded) {
      return Column(
        children: [
          Padding(
            padding: const EdgeInsets.fromLTRB(20, 16, 20, 8),
            child: Row(
              children: [
                Text('Timetable',
                    style: Theme.of(context).textTheme.headlineSmall?.copyWith(fontWeight: FontWeight.w800)),
              ],
            ),
          ),
          Expanded(child: content),
        ],
      );
    }
    return Scaffold(appBar: AppBar(title: const Text('Timetable')), body: SafeArea(top: false, child: content));
  }
}
