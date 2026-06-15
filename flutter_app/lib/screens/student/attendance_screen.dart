import 'package:fl_chart/fl_chart.dart';
import 'package:flutter/material.dart';
import '../../data/mock_data.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';

class AttendanceScreen extends StatelessWidget {
  const AttendanceScreen({super.key});

  @override
  Widget build(BuildContext context) {
    final days = Mock.attendance();
    final school = days.where((d) => d.date.weekday != DateTime.sunday).toList();
    final present = school.where((d) => d.present).length;
    final pct = present / school.length;

    return FeatureScaffold(
      title: 'Attendance',
      body: ListView(
        padding: const EdgeInsets.fromLTRB(20, 8, 20, 28),
        children: [
          SoftCard(
            padding: const EdgeInsets.all(20),
            child: Row(
              children: [
                SizedBox(
                  width: 120,
                  height: 120,
                  child: Stack(
                    alignment: Alignment.center,
                    children: [
                      PieChart(PieChartData(
                        startDegreeOffset: -90,
                        sectionsSpace: 3,
                        centerSpaceRadius: 40,
                        sections: [
                          PieChartSectionData(
                              value: pct * 100, color: AppColors.teal, radius: 16, showTitle: false),
                          PieChartSectionData(
                              value: (1 - pct) * 100,
                              color: AppColors.line,
                              radius: 12,
                              showTitle: false),
                        ],
                      )),
                      Column(
                        mainAxisSize: MainAxisSize.min,
                        children: [
                          Text('${(pct * 100).round()}%',
                              style: const TextStyle(fontSize: 24, fontWeight: FontWeight.w800)),
                          const Text('Present', style: TextStyle(color: AppColors.inkSoft, fontSize: 12)),
                        ],
                      ),
                    ],
                  ),
                ),
                const SizedBox(width: 20),
                Expanded(
                  child: Column(
                    crossAxisAlignment: CrossAxisAlignment.start,
                    children: [
                      _legendRow('Present', '$present days', AppColors.teal),
                      const SizedBox(height: 12),
                      _legendRow('Absent', '${school.length - present} days', AppColors.accent),
                      const SizedBox(height: 12),
                      _legendRow('Total', '${school.length} days', AppColors.inkSoft),
                    ],
                  ),
                ),
              ],
            ),
          ),
          const SizedBox(height: 8),
          const SectionHeader('June 2026'),
          SoftCard(
            child: Column(
              children: [
                Row(
                  mainAxisAlignment: MainAxisAlignment.spaceBetween,
                  children: ['S', 'M', 'T', 'W', 'T', 'F', 'S']
                      .map((d) => SizedBox(
                          width: 32,
                          child: Text(d,
                              textAlign: TextAlign.center,
                              style: const TextStyle(
                                  color: AppColors.inkSoft, fontWeight: FontWeight.w700, fontSize: 12))))
                      .toList(),
                ),
                const SizedBox(height: 12),
                _calendarGrid(days),
              ],
            ),
          ),
          const SizedBox(height: 16),
          Row(
            children: [
              _dot(AppColors.teal, 'Present'),
              const SizedBox(width: 18),
              _dot(AppColors.accent, 'Absent'),
              const SizedBox(width: 18),
              _dot(AppColors.line, 'Holiday'),
            ],
          ),
        ],
      ),
    );
  }

  Widget _calendarGrid(List days) {
    // June 2026 starts on a Monday (weekday 1). Leading blanks for Sun-based grid.
    final first = (days.first.date.weekday) % 7; // Sunday=0
    final cells = <Widget>[];
    for (int i = 0; i < first; i++) {
      cells.add(const SizedBox(width: 32, height: 32));
    }
    for (final d in days) {
      final weekend = d.date.weekday == DateTime.sunday;
      final Color c = weekend
          ? AppColors.line
          : (d.present ? AppColors.teal : AppColors.accent);
      cells.add(Container(
        width: 32,
        height: 32,
        alignment: Alignment.center,
        decoration: BoxDecoration(
          color: c.withOpacity(weekend ? 0.4 : 0.16),
          borderRadius: BorderRadius.circular(10),
        ),
        child: Text('${d.date.day}',
            style: TextStyle(
                color: weekend ? AppColors.inkSoft : c,
                fontWeight: FontWeight.w700,
                fontSize: 12.5)),
      ));
    }
    return Wrap(spacing: 7, runSpacing: 7, children: cells);
  }

  Widget _legendRow(String label, String value, Color color) {
    return Row(
      children: [
        Container(width: 10, height: 10, decoration: BoxDecoration(color: color, shape: BoxShape.circle)),
        const SizedBox(width: 10),
        Text(label, style: const TextStyle(color: AppColors.inkSoft, fontSize: 13)),
        const Spacer(),
        Text(value, style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 13.5)),
      ],
    );
  }

  Widget _dot(Color c, String t) => Row(
        children: [
          Container(width: 12, height: 12, decoration: BoxDecoration(color: c, borderRadius: BorderRadius.circular(4))),
          const SizedBox(width: 6),
          Text(t, style: const TextStyle(fontSize: 12.5, color: AppColors.inkSoft)),
        ],
      );
}
