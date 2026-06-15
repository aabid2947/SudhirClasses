import 'package:flutter/material.dart';
import '../../data/mock_data.dart';
import '../../data/models.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';

class MarkAttendanceScreen extends StatefulWidget {
  const MarkAttendanceScreen({super.key});

  @override
  State<MarkAttendanceScreen> createState() => _MarkAttendanceScreenState();
}

class _MarkAttendanceScreenState extends State<MarkAttendanceScreen> {
  final List<StudentRow> _roster = Mock.classRoster();

  int get _present => _roster.where((s) => s.present).length;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Mark Attendance')),
      body: SafeArea(
        top: false,
        child: Column(
          children: [
            Padding(
              padding: const EdgeInsets.fromLTRB(20, 4, 20, 12),
              child: SoftCard(
                color: AppColors.primarySoft,
                child: Row(
                  children: [
                    const Icon(Icons.groups_2_outlined, color: AppColors.primary),
                    const SizedBox(width: 12),
                    const Expanded(
                      child: Column(
                        crossAxisAlignment: CrossAxisAlignment.start,
                        children: [
                          Text('Maths · Class XII-A',
                              style: TextStyle(fontWeight: FontWeight.w800, fontSize: 15)),
                          Text('15 June 2026 · 08:00 AM',
                              style: TextStyle(color: AppColors.inkSoft, fontSize: 12.5)),
                        ],
                      ),
                    ),
                    Column(
                      children: [
                        Text('$_present/${_roster.length}',
                            style: const TextStyle(
                                color: AppColors.primary, fontWeight: FontWeight.w800, fontSize: 18)),
                        const Text('present', style: TextStyle(color: AppColors.inkSoft, fontSize: 11)),
                      ],
                    ),
                  ],
                ),
              ),
            ),
            Padding(
              padding: const EdgeInsets.symmetric(horizontal: 20),
              child: Row(
                children: [
                  TextButton.icon(
                    onPressed: () => setState(() {
                      for (final s in _roster) {
                        s.present = true;
                      }
                    }),
                    icon: const Icon(Icons.done_all, size: 18),
                    label: const Text('Mark all present'),
                    style: TextButton.styleFrom(foregroundColor: AppColors.green),
                  ),
                  const Spacer(),
                ],
              ),
            ),
            Expanded(
              child: ListView.separated(
                padding: const EdgeInsets.fromLTRB(20, 4, 20, 100),
                itemCount: _roster.length,
                separatorBuilder: (_, __) => const SizedBox(height: 10),
                itemBuilder: (_, i) {
                  final s = _roster[i];
                  return SoftCard(
                    padding: const EdgeInsets.symmetric(horizontal: 14, vertical: 10),
                    child: Row(
                      children: [
                        Avatar(s.name.split(' ').map((e) => e[0]).take(2).join(),
                            size: 40,
                            gradient: s.present ? AppColors.tealGradient : AppColors.coralGradient),
                        const SizedBox(width: 12),
                        Expanded(
                          child: Column(
                            crossAxisAlignment: CrossAxisAlignment.start,
                            children: [
                              Text(s.name, style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 14)),
                              Text('Roll ${s.roll}', style: const TextStyle(color: AppColors.inkSoft, fontSize: 12)),
                            ],
                          ),
                        ),
                        _toggle(s),
                      ],
                    ),
                  );
                },
              ),
            ),
          ],
        ),
      ),
      floatingActionButton: FloatingActionButton.extended(
        onPressed: () {
          demoToast(context, 'Attendance saved · $_present present');
          Navigator.of(context).pop();
        },
        backgroundColor: AppColors.primary,
        icon: const Icon(Icons.save_outlined, color: Colors.white),
        label: const Text('Submit', style: TextStyle(color: Colors.white, fontWeight: FontWeight.w700)),
      ),
    );
  }

  Widget _toggle(StudentRow s) {
    return Container(
      decoration: BoxDecoration(color: AppColors.bg, borderRadius: BorderRadius.circular(12)),
      padding: const EdgeInsets.all(3),
      child: Row(
        children: [
          _seg('P', s.present, AppColors.green, () => setState(() => s.present = true)),
          _seg('A', !s.present, AppColors.accent, () => setState(() => s.present = false)),
        ],
      ),
    );
  }

  Widget _seg(String label, bool active, Color color, VoidCallback onTap) {
    return GestureDetector(
      onTap: onTap,
      child: AnimatedContainer(
        duration: const Duration(milliseconds: 150),
        width: 38,
        height: 32,
        alignment: Alignment.center,
        decoration: BoxDecoration(
          color: active ? color : Colors.transparent,
          borderRadius: BorderRadius.circular(10),
        ),
        child: Text(label,
            style: TextStyle(
                color: active ? Colors.white : AppColors.inkSoft,
                fontWeight: FontWeight.w800,
                fontSize: 13)),
      ),
    );
  }
}
