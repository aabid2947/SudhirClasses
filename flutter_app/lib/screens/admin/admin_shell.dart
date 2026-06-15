import 'package:flutter/material.dart';
import '../../theme/app_theme.dart';
import 'admin_dashboard.dart';
import 'masters_screen.dart';
import 'enquiries_screen.dart';
import 'data_management_screen.dart';

class AdminShell extends StatefulWidget {
  const AdminShell({super.key});

  @override
  State<AdminShell> createState() => _AdminShellState();
}

class _AdminShellState extends State<AdminShell> {
  int _index = 0;
  final _pages = const [
    AdminDashboard(),
    MastersScreen(),
    EnquiriesScreen(),
    DataManagementScreen(),
  ];

  static const _items = [
    (Icons.dashboard_rounded, 'Dashboard'),
    (Icons.dataset_outlined, 'Masters'),
    (Icons.contact_phone_outlined, 'Enquiries'),
    (Icons.settings_outlined, 'Manage'),
  ];

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: SafeArea(bottom: false, child: _pages[_index]),
      bottomNavigationBar: NavigationBarTheme(
        data: NavigationBarThemeData(
          backgroundColor: AppColors.surface,
          indicatorColor: AppColors.primarySoft,
          labelTextStyle: WidgetStateProperty.resolveWith((s) => TextStyle(
                fontSize: 11.5,
                fontWeight: FontWeight.w700,
                color: s.contains(WidgetState.selected) ? AppColors.primary : AppColors.inkSoft,
              )),
        ),
        child: NavigationBar(
          height: 68,
          selectedIndex: _index,
          onDestinationSelected: (i) => setState(() => _index = i),
          destinations: [
            for (final it in _items)
              NavigationDestination(
                icon: Icon(it.$1, color: AppColors.inkSoft),
                selectedIcon: Icon(it.$1, color: AppColors.primary),
                label: it.$2,
              ),
          ],
        ),
      ),
    );
  }
}
