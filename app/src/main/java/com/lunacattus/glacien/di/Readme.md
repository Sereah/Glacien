### @BindsInstance
用在 @Component.Builder 的方法上。
它允许你在构建 Component 时，将一个已经存在的实例（比如 Application 的 Context）绑定到依赖图中，
这样 Dagger 就可以在需要时使用它。

### @Component
用在接口上（如 ApplicationComponent）。
这是 Dagger 的核心，它将 @Module 提供的依赖和 @Inject 请求的依赖关联起来。
Dagger 会自动生成这个接口的实现类（DaggerApplicationComponent）。
modules 属性指定了该组件包含哪些模块。