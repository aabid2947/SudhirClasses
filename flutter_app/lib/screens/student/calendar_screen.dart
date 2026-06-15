import 'package:flutter/material.dart';
import 'package:table_calendar/table_calendar.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';

class CalendarScreen extends StatefulWidget {
  const CalendarScreen({super.key});

  @override
  State<CalendarScreen> createState() => _CalendarScreenState();
}

class _CalendarScreenState extends State<CalendarScreen> {
  DateTime _focused = DateTime(2026, 6, 15);
  DateTime _selected = DateTime(2026, 6, 15);

  // Demo events keyed by day.
  static final _events = <DateTime, List<_Ev>>{
    DateTime(2026, 6, 21): [const _Ev('Holiday — Centre closed', AppColors.accent)],
    DateTime(2026, 6, 22): [const _Ev('Physics Prelim', AppColors.blue)],
    DateTime(2026, 6, 24): [const _Ev('Chemistry Prelim', AppColors.teal)],
    DateTime(2026, 6, 26): [const _Ev('Maths Prelim', AppColors.violet)],
    DateTime(2026, 6, 15): [
      const _Ev('PTA Meeting · 5 PM', AppColors.amber),
      const _Ev('Maths doubt clinic', AppColors.violet),
    ],
  };

  List<_Ev> _eventsFor(DateTime d) => _events[DateTime(d.year, d.month, d.day)] ?? const [];

  @override
  Widget build(BuildContext context) {
    final dayEvents = _eventsFor(_selected);
    return FeatureScaffold(
      title: 'Calendar',
      body: ListView(
        padding: const EdgeInsets.fromLTRB(20, 12, 20, 28),
        children: [
          SoftCard(
            child: TableCalendar(
              firstDay: DateTime(2025, 1, 1),
              lastDay: DateTime(2027, 12, 31),
              focusedDay: _focused,
              selectedDayPredicate: (d) => isSameDay(d, _selected),
              eventLoader: _eventsFor,
              onDaySelected: (sel, foc) => setState(() {
                _selected = sel;
                _focused = foc;
              }),
              calendarStyle: CalendarStyle(
                todayDecoration: BoxDecoration(
                    color: AppColors.primary.withOpacity(0.18), shape: BoxShape.circle),
                todayTextStyle: const TextStyle(color: AppColors.primaryDark, fontWeight: FontWeight.w700),
                selectedDecoration: const BoxDecoration(
                    gradient: LinearGradient(colors: AppColors.heroGradient), shape: BoxShape.circle),
                markerDecoration: const BoxDecoration(color: AppColors.accent, shape: BoxShape.circle),
                markersMaxCount: 3,
                weekendTextStyle: const TextStyle(color: AppColors.inkSoft),
              ),
              headerStyle: const HeaderStyle(
                formatButtonVisible: false,
                titleCentered: true,
                titleTextStyle: TextStyle(fontWeight: FontWeight.w800, fontSize: 16),
              ),
            ),
          ),
          const SizedBox(height: 8),
          SectionHeader('Events · ${_selected.day}/${_selected.month}'),
          if (dayEvents.isEmpty)
            SoftCard(
              child: Row(
                children: const [
                  Icon(Icons.event_available_outlined, color: AppColors.inkSoft),
                  SizedBox(width: 12),
                  Text('No events scheduled', style: TextStyle(color: AppColors.inkSoft)),
                ],
              ),
            )
          else
            ...dayEvents.map((e) => Padding(
                  padding: const EdgeInsets.only(bottom: 12),
                  child: SoftCard(
                    child: Row(
                      children: [
                        Container(
                            width: 10,
                            height: 10,
                            decoration: BoxDecoration(color: e.color, shape: BoxShape.circle)),
                        const SizedBox(width: 14),
                        Expanded(
                            child: Text(e.title,
                                style: const TextStyle(fontWeight: FontWeight.w600, fontSize: 14))),
                      ],
                    ),
                  ),
                )),
        ],
      ),
    );
  }
}

class _Ev {
  final String title;
  final Color color;
  const _Ev(this.title, this.color);
}
