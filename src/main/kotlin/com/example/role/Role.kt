package com.example.role

import com.example.permission.Permission
import jakarta.persistence.*
import org.hibernate.annotations.GenericGenerator
import java.util.*
import kotlin.collections.HashSet

@Entity
@Table(name="roles")
class Role (
    @Column(nullable = false)
    var name: String = "",

    @ManyToMany
    @JoinTable(
        name = "role_to_permission",
        joinColumns = [JoinColumn(name = "permisson_id")],
        inverseJoinColumns = [JoinColumn(name = "permission_id")],
        indexes = [
            Index(name = "idx_role_permission_role", columnList = "role_id"),
            Index(name = "idx_role_permission_permission", columnList = "permission_id"),
        ]
    )
    var permission: MutableSet<Permission> = HashSet()
) {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name="UUID", type = org.hibernate.id.UUIDGenerator::class)
    @Column(name = "id", updatable = false, nullable = false)
    var id: UUID? = null

//    fun addPermission(permission: Permission){
//        permission.add(permission)
//    }
}