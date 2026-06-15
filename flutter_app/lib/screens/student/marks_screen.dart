import 'package:fl_chart/fl_chart.dart';
import 'package:flutter/material.dart';
import '../../data/mock_data.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';

class MarksScreen extends StatelessWidget {
  const MarksScreen({super.key});

  @override
  Widget build(BuildContext context) {
    final marks = Mock.marks;
    final avg = marks.map((m) => m.pct).reduce((a, b) => a + b) / marks.length;

    return FeatureScaffold(
      title: 'Test Marks',
      body: ListView(
        padding: const EdgeInsets.fromLTRB(20, 8, 20, 28),
        children: [
          Container(
            padding: const EdgeInsets.all(20),
            decoration: BoxDecoration(
              gradient: const LinearGradient(colors: AppColors.violetGradient),
              borderRadius: BorderRadius.circular(22),
              boxShadow: [BoxShadow(color: AppColors.violet.withOpacity(0.3), blurRadius: 16, offset: const Offset(0, 8))],
            ),
            child: Row(
              children: [
                Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    Text('Unit Test III · Average',
                        style: TextStyle(color: Colors.white.withOpacity(0.9), fontSize: 13)),
                    const SizedBox(height: 6),
                    Text('${(avg * 100).round()}%',
                        style: const TextStyle(color: Colors.white, fontSize: 34, fontWeight: FontWeight.w800)),
                    const SizedBox(height: 2),
                    const Text('Class rank · 4 of 32',
                        style: TextStyle(color: Colors.white, fontSize: 12.5, fontWeight: FontWeight.w600)),
                  ],
                ),
                const Spacer(),
                const Icon(Icons.emoji_events_rounded, color: Colors.white, size: 56),
              ],
            ),
          ),
          const SizedBox(height: 20),
          const SectionHeader('Subject-wise score'),
          SoftCard(
            padding: const EdgeInsets.fromLTRB(8, 24, 16, 8),
            child: SizedBox(
              height: 200,
              child: BarChart(BarChartData(
                maxY: 100,
                borderData: FlBorderData(show: false),
                gridData: FlGridData(
                  show: true,
                  drawVerticalLine: false,
                  horizontalInterval: 25,
                  getDrawingHorizontalLine: (_) =>
                      const FlLine(color: AppColors.line, strokeWidth: 1),
                ),
                titlesData: FlTitlesData(
                  topTitles: const AxisTitles(sideTitles: SideTitles(showTitles: false)),
                  rightTitles: const AxisTitles(sideTitles: SideTitles(showTitles: false)),
                  leftTitles: AxisTitles(
                      sideTitles: SideTitles(showTitles: true, reservedSize: 30, interval: 25,
                          getTitlesWidget: (v, _) => Text('${v.toInt()}',
                              style: const TextStyle(color: AppColors.inkSoft, fontSize: 10)))),
                  bottomTitles: AxisTitles(
                    sideTitles: SideTitles(
                      showTitles: true,
                      getTitlesWidget: (v, _) => Padding(
                        padding: const EdgeInsets.only(top: 6),
                        child: Text(marks[v.toInt()].subject.substring(0, 3),
                            style: const TextStyle(color: AppColors.inkSoft, fontSize: 11, fontWeight: FontWeight.w600)),
                      ),
                    ),
                  ),
                ),
                barGroups: [
                  for (int i = 0; i < marks.length; i++)
                    BarChartGroupData(x: i, barRods: [
                      BarChartRodData(
                        toY: marks[i].marks.toDouble(),
                        width: 18,
                        borderRadius: BorderRadius.circular(6),
                        gradient: const LinearGradient(
                            colors: AppColors.violetGradient,
                            begin: Alignment.bottomCenter,
                            end: Alignment.topCenter),
                      ),
                    ]),
                ],
              )),
            ),
          ),
          const SizedBox(height: 16),
          ...marks.map((m) => Padding(
                padding: const EdgeInsets.only(bottom: 12),
                child: SoftCard(
                  child: Row(
                    children: [
                      Expanded(
                        child: Column(
                          crossAxisAlignment: CrossAxisAlignment.start,
                          children: [
                            Text(m.subject, style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 14.5)),
                            const SizedBox(height: 8),
                            ClipRRect(
                              borderRadius: BorderRadius.circular(8),
                              child: LinearProgressIndicator(
                                value: m.pct,
                                minHeight: 7,
                                backgroundColor: AppColors.line,
                                color: m.pct >= 0.8
                                    ? AppColors.green
                                    : m.pct >= 0.6
                                        ? AppColors.amber
                                        : AppColors.accent,
                              ),
                            ),
                          ],
                        ),
                      ),
                      const SizedBox(width: 16),
                      Text('${m.marks}/${m.total}',
                          style: const TextStyle(fontWeight: FontWeight.w800, fontSize: 15)),
                    ],
                  ),
                ),
              )),
        ],
      ),
    );
  }
}
