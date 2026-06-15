import 'package:fl_chart/fl_chart.dart';
import 'package:flutter/material.dart';
import '../../data/mock_data.dart';
import '../../theme/app_theme.dart';
import '../../widgets/common.dart';
import '../login_screen.dart';

class AdminDashboard extends StatelessWidget {
  const AdminDashboard({super.key});

  static const _months = ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun'];
  static const _collections = [4.2, 5.1, 4.8, 6.0, 5.6, 6.8]; // in lakhs

  @override
  Widget build(BuildContext context) {
    return ListView(
      padding: const EdgeInsets.fromLTRB(20, 16, 20, 28),
      children: [
        Row(
          children: [
            Expanded(
              child: Column(
                crossAxisAlignment: CrossAxisAlignment.start,
                children: [
                  Text('Admin Panel', style: TextStyle(color: AppColors.inkSoft, fontSize: 14)),
                  const SizedBox(height: 2),
                  Text(Mock.admin.name, style: const TextStyle(fontSize: 22, fontWeight: FontWeight.w800)),
                ],
              ),
            ),
            PopupMenuButton<int>(
              onSelected: (_) => Navigator.of(context).pushAndRemoveUntil(
                MaterialPageRoute(builder: (_) => const LoginScreen()),
                (_) => false,
              ),
              itemBuilder: (_) => const [PopupMenuItem(value: 0, child: Text('Log out'))],
              child: const Avatar('SD', size: 50, gradient: AppColors.coralGradient),
            ),
          ],
        ),
        const SizedBox(height: 20),
        GridView.count(
          shrinkWrap: true,
          physics: const NeverScrollableScrollPhysics(),
          crossAxisCount: 2,
          mainAxisSpacing: 12,
          crossAxisSpacing: 12,
          childAspectRatio: 1.5,
          children: [
            _kpi('Students', '1,284', '+38 this month', Icons.school_outlined, AppColors.heroGradient),
            _kpi('Faculty', '62', '4 on leave', Icons.co_present_outlined, AppColors.violetGradient),
            _kpi('Fees collected', '₹6.8L', 'June 2026', Icons.payments_outlined, AppColors.tealGradient),
            _kpi('New enquiries', '23', '5 today', Icons.contact_phone_outlined, AppColors.coralGradient),
          ],
        ),
        const SizedBox(height: 8),
        const SectionHeader('Fee collection trend'),
        SoftCard(
          padding: const EdgeInsets.fromLTRB(8, 24, 16, 12),
          child: SizedBox(
            height: 200,
            child: LineChart(LineChartData(
              minY: 0,
              maxY: 8,
              gridData: FlGridData(
                show: true,
                drawVerticalLine: false,
                horizontalInterval: 2,
                getDrawingHorizontalLine: (_) => const FlLine(color: AppColors.line, strokeWidth: 1),
              ),
              borderData: FlBorderData(show: false),
              titlesData: FlTitlesData(
                topTitles: const AxisTitles(sideTitles: SideTitles(showTitles: false)),
                rightTitles: const AxisTitles(sideTitles: SideTitles(showTitles: false)),
                leftTitles: AxisTitles(
                    sideTitles: SideTitles(showTitles: true, interval: 2, reservedSize: 32,
                        getTitlesWidget: (v, _) => Text('${v.toInt()}L',
                            style: const TextStyle(color: AppColors.inkSoft, fontSize: 10)))),
                bottomTitles: AxisTitles(
                    sideTitles: SideTitles(showTitles: true,
                        getTitlesWidget: (v, _) => Padding(
                            padding: const EdgeInsets.only(top: 6),
                            child: Text(_months[v.toInt() % 6],
                                style: const TextStyle(color: AppColors.inkSoft, fontSize: 11))))),
              ),
              lineBarsData: [
                LineChartBarData(
                  spots: [for (int i = 0; i < _collections.length; i++) FlSpot(i.toDouble(), _collections[i])],
                  isCurved: true,
                  barWidth: 4,
                  gradient: const LinearGradient(colors: AppColors.heroGradient),
                  dotData: FlDotData(
                    show: true,
                    getDotPainter: (s, _, __, ___) =>
                        FlDotCirclePainter(radius: 4, color: AppColors.primary, strokeWidth: 2, strokeColor: Colors.white),
                  ),
                  belowBarData: BarAreaData(
                    show: true,
                    gradient: LinearGradient(
                      colors: [AppColors.primary.withOpacity(0.22), AppColors.primary.withOpacity(0.0)],
                      begin: Alignment.topCenter,
                      end: Alignment.bottomCenter,
                    ),
                  ),
                ),
              ],
            )),
          ),
        ),
        const SizedBox(height: 8),
        const SectionHeader('Quick actions'),
        Row(
          children: [
            Expanded(child: _action(context, Icons.person_add_alt_1_outlined, 'Add Student', AppColors.blue)),
            const SizedBox(width: 12),
            Expanded(child: _action(context, Icons.group_add_outlined, 'Add Staff', AppColors.violet)),
          ],
        ),
        const SizedBox(height: 12),
        Row(
          children: [
            Expanded(child: _action(context, Icons.campaign_outlined, 'Broadcast', AppColors.teal)),
            const SizedBox(width: 12),
            Expanded(child: _action(context, Icons.summarize_outlined, 'Reports', AppColors.amber)),
          ],
        ),
      ],
    );
  }

  Widget _kpi(String label, String value, String sub, IconData icon, List<Color> g) {
    return Container(
      padding: const EdgeInsets.all(16),
      decoration: BoxDecoration(
        gradient: LinearGradient(colors: g, begin: Alignment.topLeft, end: Alignment.bottomRight),
        borderRadius: BorderRadius.circular(20),
        boxShadow: [BoxShadow(color: g.last.withOpacity(0.3), blurRadius: 14, offset: const Offset(0, 8))],
      ),
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Row(
            children: [
              Icon(icon, color: Colors.white, size: 20),
              const Spacer(),
              Icon(Icons.trending_up, color: Colors.white.withOpacity(0.7), size: 16),
            ],
          ),
          const Spacer(),
          Text(value, style: const TextStyle(color: Colors.white, fontSize: 22, fontWeight: FontWeight.w800)),
          Text(label, style: TextStyle(color: Colors.white.withOpacity(0.92), fontSize: 12.5, fontWeight: FontWeight.w600)),
          const SizedBox(height: 2),
          Text(sub, style: TextStyle(color: Colors.white.withOpacity(0.75), fontSize: 10.5)),
        ],
      ),
    );
  }

  Widget _action(BuildContext context, IconData icon, String label, Color color) {
    return SoftCard(
      onTap: () => demoToast(context),
      padding: const EdgeInsets.symmetric(vertical: 18),
      child: Column(
        children: [
          Container(
            width: 46,
            height: 46,
            decoration: BoxDecoration(color: color.withOpacity(0.12), borderRadius: BorderRadius.circular(14)),
            child: Icon(icon, color: color, size: 24),
          ),
          const SizedBox(height: 10),
          Text(label, style: const TextStyle(fontWeight: FontWeight.w700, fontSize: 13)),
        ],
      ),
    );
  }
}
