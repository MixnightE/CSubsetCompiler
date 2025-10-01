// Generated from /Users/lo/code/files/編譯器設計/mycompiler/src/grammar/myCompiler.g4 by ANTLR 4.13.1

	package grammar.runtime;
	import java.util.*;
  import java.util.stream.Collectors;
	import type.*;
	import type.PrimitiveType.Primitive;
	import type.SymbolTable.VarInfo;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link myCompiler}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface myCompilerVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link myCompiler#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(myCompiler.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#translationUnit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTranslationUnit(myCompiler.TranslationUnitContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#externalDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExternalDeclaration(myCompiler.ExternalDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#types}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypes(myCompiler.TypesContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#primitiveType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimitiveType(myCompiler.PrimitiveTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#structType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStructType(myCompiler.StructTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#unionType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnionType(myCompiler.UnionTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#enumType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumType(myCompiler.EnumTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#aliasType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAliasType(myCompiler.AliasTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(myCompiler.LiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#functionDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDefinition(myCompiler.FunctionDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#parameterVarList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterVarList(myCompiler.ParameterVarListContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#functionCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCall(myCompiler.FunctionCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#argsList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgsList(myCompiler.ArgsListContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#arg}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArg(myCompiler.ArgContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(myCompiler.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#declaratorList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaratorList(myCompiler.DeclaratorListContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#declarator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclarator(myCompiler.DeclaratorContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#pointer}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPointer(myCompiler.PointerContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(myCompiler.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(myCompiler.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(myCompiler.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#switchStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchStatement(myCompiler.SwitchStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#whileStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStatement(myCompiler.WhileStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#doWhileStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDoWhileStatement(myCompiler.DoWhileStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#forStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStatement(myCompiler.ForStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#jumpStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJumpStatement(myCompiler.JumpStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#labelStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLabelStatement(myCompiler.LabelStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#assignStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignStatement(myCompiler.AssignStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#functionCallStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCallStatement(myCompiler.FunctionCallStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#declarationStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclarationStatement(myCompiler.DeclarationStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#expressionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionStatement(myCompiler.ExpressionStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#prefixStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrefixStatement(myCompiler.PrefixStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#postfixStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostfixStatement(myCompiler.PostfixStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryExpression(myCompiler.PrimaryExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#postfixExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostfixExpression(myCompiler.PostfixExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#postfixSuffix}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostfixSuffix(myCompiler.PostfixSuffixContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#unaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryExpression(myCompiler.UnaryExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#multiplicativeExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMultiplicativeExpression(myCompiler.MultiplicativeExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#additiveExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdditiveExpression(myCompiler.AdditiveExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#shiftExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShiftExpression(myCompiler.ShiftExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#relationalExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelationalExpression(myCompiler.RelationalExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#equalityExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqualityExpression(myCompiler.EqualityExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#andExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAndExpression(myCompiler.AndExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#xorExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitXorExpression(myCompiler.XorExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#orExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrExpression(myCompiler.OrExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#logicAndExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicAndExpression(myCompiler.LogicAndExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#logicOrExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicOrExpression(myCompiler.LogicOrExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#conditionalExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConditionalExpression(myCompiler.ConditionalExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#assignmentExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentExpression(myCompiler.AssignmentExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link myCompiler#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(myCompiler.ExpressionContext ctx);
}