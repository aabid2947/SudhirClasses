import 'package:flutter/material.dart';
import '../data/models.dart';
import '../theme/app_theme.dart';
import '../widgets/common.dart';
import 'student/student_shell.dart';
import 'staff/staff_shell.dart';
import 'admin/admin_shell.dart';

class LoginScreen extends StatefulWidget {
  const LoginScreen({super.key});

  @override
  State<LoginScreen> createState() => _LoginScreenState();
}

class _LoginScreenState extends State<LoginScreen> {
  UserRole _role = UserRole.student;
  final _id = TextEditingController(text: 'demo');
  final _pwd = TextEditingController(text: '••••••');
  bool _obscure = true;

  @override
  void dispose() {
    _id.dispose();
    _pwd.dispose();
    super.dispose();
  }

  void _login() {
    final Widget target = switch (_role) {
      UserRole.student => const StudentShell(),
      UserRole.staff => const StaffShell(),
      UserRole.admin => const AdminShell(),
    };
    Navigator.of(context).pushReplacement(
      PageRouteBuilder(
        transitionDuration: const Duration(milliseconds: 420),
        pageBuilder: (_, a, __) => FadeTransition(
          opacity: a,
          child: SlideTransition(
            position: Tween(begin: const Offset(0, 0.04), end: Offset.zero).animate(a),
            child: target,
          ),
        ),
      ),
    );
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: ListView(
        padding: EdgeInsets.zero,
        children: [
          _header(context),
          Padding(
            padding: const EdgeInsets.fromLTRB(20, 24, 20, 32),
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                Text('Sign in as',
                    style: Theme.of(context)
                        .textTheme
                        .titleMedium
                        ?.copyWith(fontWeight: FontWeight.w800)),
                const SizedBox(height: 12),
                _roleSelector(),
                const SizedBox(height: 24),
                _label('User ID'),
                TextField(
                  controller: _id,
                  decoration: const InputDecoration(
                    hintText: 'Enter your ID',
                    prefixIcon: Icon(Icons.person_outline, color: AppColors.inkSoft),
                  ),
                ),
                const SizedBox(height: 16),
                _label('Password'),
                TextField(
                  controller: _pwd,
                  obscureText: _obscure,
                  decoration: InputDecoration(
                    hintText: 'Enter your password',
                    prefixIcon: const Icon(Icons.lock_outline, color: AppColors.inkSoft),
                    suffixIcon: IconButton(
                      icon: Icon(_obscure ? Icons.visibility_off_outlined : Icons.visibility_outlined,
                          color: AppColors.inkSoft),
                      onPressed: () => setState(() => _obscure = !_obscure),
                    ),
                  ),
                ),
                const SizedBox(height: 10),
                Align(
                  alignment: Alignment.centerRight,
                  child: TextButton(
                    onPressed: () => demoToast(context, 'Password reset is available in the live build'),
                    child: const Text('Forgot password?',
                        style: TextStyle(color: AppColors.primary, fontWeight: FontWeight.w700)),
                  ),
                ),
                const SizedBox(height: 6),
                SizedBox(
                  width: double.infinity,
                  child: ElevatedButton(
                    onPressed: _login,
                    child: const Text('Sign in'),
                  ),
                ),
                const SizedBox(height: 18),
                Center(
                  child: Text('Demo build · pick a role and continue',
                      style: TextStyle(color: AppColors.inkSoft, fontSize: 12.5)),
                ),
              ],
            ),
          ),
        ],
      ),
    );
  }

  Widget _header(BuildContext context) {
    return Container(
      padding: EdgeInsets.fromLTRB(24, MediaQuery.of(context).padding.top + 40, 24, 36),
      decoration: const BoxDecoration(
        gradient: LinearGradient(
          colors: AppColors.heroGradient,
          begin: Alignment.topLeft,
          end: Alignment.bottomRight,
        ),
        borderRadius: BorderRadius.only(
          bottomLeft: Radius.circular(34),
          bottomRight: Radius.circular(34),
        ),
      ),
      child: Column(
        crossAxisAlignment: CrossAxisAlignment.start,
        children: [
          Container(
            width: 56,
            height: 56,
            decoration: BoxDecoration(
              color: Colors.white,
              borderRadius: BorderRadius.circular(18),
            ),
            child: const Icon(Icons.school_rounded, color: AppColors.primary, size: 32),
          ),
          const SizedBox(height: 18),
          const Text('Welcome back 👋',
              style: TextStyle(color: Colors.white, fontSize: 26, fontWeight: FontWeight.w800)),
          const SizedBox(height: 6),
          Text('Sign in to your Sudhir Classes account',
              style: TextStyle(color: Colors.white.withOpacity(0.85), fontSize: 14)),
        ],
      ),
    );
  }

  Widget _roleSelector() {
    final roles = [
      (UserRole.student, 'Student', Icons.backpack_outlined),
      (UserRole.staff, 'Faculty', Icons.co_present_outlined),
      (UserRole.admin, 'Admin', Icons.admin_panel_settings_outlined),
    ];
    return Row(
      children: [
        for (final r in roles) ...[
          Expanded(
            child: GestureDetector(
              onTap: () => setState(() => _role = r.$1),
              child: AnimatedContainer(
                duration: const Duration(milliseconds: 200),
                padding: const EdgeInsets.symmetric(vertical: 16),
                decoration: BoxDecoration(
                  gradient: _role == r.$1
                      ? const LinearGradient(colors: AppColors.heroGradient)
                      : null,
                  color: _role == r.$1 ? null : AppColors.surface,
                  borderRadius: BorderRadius.circular(18),
                  border: Border.all(
                      color: _role == r.$1 ? Colors.transparent : AppColors.line),
                  boxShadow: _role == r.$1 ? kCardShadow : null,
                ),
                child: Column(
                  children: [
                    Icon(r.$3,
                        color: _role == r.$1 ? Colors.white : AppColors.inkSoft, size: 26),
                    const SizedBox(height: 8),
                    Text(r.$2,
                        style: TextStyle(
                            color: _role == r.$1 ? Colors.white : AppColors.ink,
                            fontWeight: FontWeight.w700,
                            fontSize: 13)),
                  ],
                ),
              ),
            ),
          ),
          if (r.$1 != UserRole.admin) const SizedBox(width: 12),
        ],
      ],
    );
  }

  Widget _label(String t) => Padding(
        padding: const EdgeInsets.only(left: 4, bottom: 8),
        child: Text(t,
            style: const TextStyle(fontWeight: FontWeight.w700, color: AppColors.ink, fontSize: 13.5)),
      );
}
