package org.cindustry.transpiler

import org.cindustry.parser.EnumToken
import org.cindustry.parser.InitializationToken
import org.cindustry.parser.StructToken

class ObjectsRegistry {
    val enums: MutableList<EnumData> = ArrayList()
    val structs: MutableList<StructData> = ArrayList()

    fun addEnum(enum: EnumToken, module: String){
        enums.add(EnumData(
            enum.name.word,
            module,
            enum.values.map { it.word }
        ))
    }

    fun addStruct(struct: StructToken, module: String) {
        structs.add(StructData(
            struct.name, module, struct.fields
        ))
    }

    fun findType(name: String): Type {
        return enums.find { it.name == name }?.getType()
            ?: structs.find { it.name == name }?.getType()
            ?: Type.valueOf(name)
    }
}

data class EnumData(
    val name: String,
    val from: String,
    val values: List<String>,
) {
    fun getType() = Type.enum(name)
}

data class StructData(
    val name: String,
    val from: String,
    val fields: List<InitializationToken>
) {
    fun getType() = Type.struct(name)
}