// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class shuriken_Converted<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "shuriken_converted"), "main");
	private final ModelPart group2;
	private final ModelPart group3;
	private final ModelPart group4;
	private final ModelPart group5;
	private final ModelPart group6;
	private final ModelPart group;

	public shuriken_Converted(ModelPart root) {
		this.group2 = root.getChild("group2");
		this.group3 = this.group2.getChild("group3");
		this.group4 = this.group2.getChild("group4");
		this.group5 = this.group2.getChild("group5");
		this.group6 = this.group2.getChild("group6");
		this.group = this.group2.getChild("group");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition group2 = partdefinition.addOrReplaceChild("group2", CubeListBuilder.create().texOffs(8, 5).addBox(-0.6F, 0.15F, 10.0F, 1.2F, 1.1F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(1, 15).addBox(-0.6F, -0.65F, 11.0F, 1.2F, 0.9F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, 13.35F, -9.0F, -0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r1 = group2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(5, 15).addBox(-0.5F, -2.0F, -0.5F, 1.2F, 4.1F, 1.1F, new CubeDeformation(0.0F))
		.texOffs(5, 15).addBox(-0.5F, -2.0F, -0.5F, 1.2F, 4.1F, 1.1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, -3.75F, 14.1F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r2 = group2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(8, 19).mirror().addBox(-0.5F, -1.3142F, -0.5F, 1.2F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1F, -3.0358F, 13.5F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r3 = group2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(13, 13).addBox(-0.7F, -1.5827F, 0.4239F, 1.2F, 3.2F, 1.1F, new CubeDeformation(0.0F))
		.texOffs(5, 11).mirror().addBox(-0.7F, -2.0F, -0.5F, 1.2F, 4.0F, 1.1F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1F, -2.85F, 9.9F, -0.3927F, 0.0F, 0.0F));

		PartDefinition group3 = group2.addOrReplaceChild("group3", CubeListBuilder.create().texOffs(6, 25).mirror().addBox(3.1547F, -1.2021F, 10.8812F, 0.9136F, 0.6459F, 0.4991F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-3.6115F, -0.671F, -0.1992F));

		PartDefinition group3_r1 = group3.addOrReplaceChild("group3_r1", CubeListBuilder.create().texOffs(5, 26).addBox(-0.3791F, 0.5146F, -1.6323F, 0.6636F, 0.7068F, 0.3506F, new CubeDeformation(0.0F))
		.texOffs(11, 24).addBox(-0.451F, 0.2682F, -2.728F, 0.8074F, 1.8455F, 0.6459F, new CubeDeformation(0.0F))
		.texOffs(15, 7).addBox(-0.5087F, -0.8277F, -2.9883F, 0.9228F, 1.5966F, 0.9301F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6588F, -1.7129F, 12.9746F, -0.3927F, 0.0F, 0.0F));

		PartDefinition group3_r2 = group3.addOrReplaceChild("group3_r2", CubeListBuilder.create().texOffs(16, 4).mirror().addBox(-0.2357F, 2.626F, -1.8371F, 0.5767F, 0.6459F, 0.8074F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(12, 25).addBox(-0.4962F, 1.2801F, -2.3204F, 0.8978F, 1.0059F, 0.5767F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6588F, -1.7129F, 12.9746F, -0.7854F, 0.0F, 0.0F));

		PartDefinition group3_r3 = group3.addOrReplaceChild("group3_r3", CubeListBuilder.create().texOffs(25, 25).mirror().addBox(-0.5275F, -1.9774F, -1.4546F, 0.9605F, 0.5329F, 0.5329F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(3.6588F, -1.7129F, 12.9746F, 0.3927F, 0.0F, 0.0F));

		PartDefinition group4 = group2.addOrReplaceChild("group4", CubeListBuilder.create().texOffs(2, 4).addBox(-0.596F, -0.7483F, 10.6501F, 0.9228F, 0.9051F, 0.6547F, new CubeDeformation(0.0F))
		.texOffs(22, 20).addBox(-0.5442F, 0.5844F, 11.1029F, 0.8191F, 0.5061F, 1.8623F, new CubeDeformation(0.0F))
		.texOffs(13, 16).addBox(-0.6791F, 1.4027F, 10.8294F, 1.0783F, 1.0856F, 1.7521F, new CubeDeformation(0.0F))
		.texOffs(17, 19).addBox(-0.5589F, 1.4524F, 11.8735F, 0.8593F, 0.7496F, 2.1047F, new CubeDeformation(0.0F)), PartPose.offset(0.1346F, -1.2545F, -0.0199F));

		PartDefinition group4_r1 = group4.addOrReplaceChild("group4_r1", CubeListBuilder.create().texOffs(21, 9).addBox(-0.4706F, 1.8934F, 1.7277F, 0.8359F, 0.9111F, 0.9051F, new CubeDeformation(0.0F))
		.texOffs(9, 9).mirror().addBox(-0.4568F, 0.4368F, -1.71F, 0.8191F, 0.8623F, 0.5061F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(23, 22).addBox(-0.5087F, -0.7366F, -0.5158F, 0.9228F, 0.6547F, 0.9051F, new CubeDeformation(0.0F))
		.texOffs(2, 17).addBox(-0.4769F, 0.1386F, -2.7798F, 0.8592F, 2.1047F, 0.7496F, new CubeDeformation(0.0F))
		.texOffs(8, 22).addBox(-0.5918F, -0.9055F, -3.0661F, 1.0783F, 1.7521F, 1.0856F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0873F, -1.1294F, 12.7953F, -0.3927F, 0.0F, 0.0F));

		PartDefinition group4_r2 = group4.addOrReplaceChild("group4_r2", CubeListBuilder.create().texOffs(5, 9).addBox(-0.5087F, 1.5295F, -0.8572F, 0.9228F, 0.6547F, 0.9051F, new CubeDeformation(0.0F))
		.texOffs(9, 23).mirror().addBox(-0.6436F, -1.1159F, 1.511F, 1.182F, 1.2651F, 0.8359F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(3, 21).addBox(-0.4706F, -2.1018F, 0.8748F, 0.8359F, 0.9051F, 0.9111F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0873F, -1.1294F, 12.7953F, 0.3927F, 0.0F, 0.0F));

		PartDefinition group4_r3 = group4.addOrReplaceChild("group4_r3", CubeListBuilder.create().texOffs(6, 19).addBox(-0.4568F, -0.7035F, -0.0482F, 0.8191F, 0.5061F, 0.8623F, new CubeDeformation(0.0F))
		.texOffs(10, 13).addBox(-0.5918F, -2.4734F, 0.3147F, 1.0783F, 1.0856F, 1.7521F, new CubeDeformation(0.0F))
		.texOffs(16, 19).addBox(-0.4716F, -2.1872F, -1.082F, 0.8593F, 0.7496F, 2.1047F, new CubeDeformation(0.0F))
		.texOffs(21, 23).addBox(-0.4706F, 2.4964F, -1.889F, 0.8359F, 0.9051F, 0.9111F, new CubeDeformation(0.0F))
		.texOffs(3, 23).addBox(-0.6436F, 1.1505F, -2.45F, 1.182F, 1.2651F, 0.8359F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0873F, -1.1294F, 12.7953F, -0.7854F, 0.0F, 0.0F));

		PartDefinition group5 = group2.addOrReplaceChild("group5", CubeListBuilder.create().texOffs(17, 2).addBox(-0.6314F, 3.5695F, 11.9052F, 0.9227F, 0.9301F, 1.5966F, new CubeDeformation(0.0F))
		.texOffs(15, 21).addBox(-0.5684F, 3.5933F, 13.0012F, 0.8074F, 0.6459F, 1.8455F, new CubeDeformation(0.0F))
		.texOffs(26, 25).addBox(-0.4964F, 2.7512F, 13.1788F, 0.6636F, 0.3506F, 0.7068F, new CubeDeformation(0.0F)), PartPose.offset(0.1647F, -3.3435F, -1.018F));

		PartDefinition group5_r1 = group5.addOrReplaceChild("group5_r1", CubeListBuilder.create().texOffs(0, 25).addBox(-0.4803F, -0.2665F, -0.2665F, 0.9605F, 0.5329F, 0.5329F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1647F, 3.5259F, 15.7845F, 0.3927F, 0.0F, 0.0F));

		PartDefinition group5_r2 = group5.addOrReplaceChild("group5_r2", CubeListBuilder.create().texOffs(14, 24).mirror().addBox(-0.5041F, 1.6332F, -0.7276F, 0.9136F, 0.4991F, 0.6459F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1174F, 0.9596F, 13.7934F, 0.3927F, 0.0F, 0.0F));

		PartDefinition group5_r3 = group5.addOrReplaceChild("group5_r3", CubeListBuilder.create().texOffs(23, 12).addBox(-0.341F, 1.9452F, 1.8573F, 0.5767F, 0.8074F, 0.6459F, new CubeDeformation(0.0F))
		.texOffs(24, 16).addBox(-0.514F, 2.6592F, 0.5115F, 0.9227F, 0.5767F, 1.0059F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1174F, 0.9596F, 13.7934F, -0.3927F, 0.0F, 0.0F));

		PartDefinition group5_r4 = group5.addOrReplaceChild("group5_r4", CubeListBuilder.create().texOffs(25, 25).addBox(-0.5275F, 2.7344F, 0.3619F, 0.9605F, 0.5329F, 0.5329F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1174F, 0.9596F, 13.7934F, -0.7854F, 0.0F, 0.0F));

		PartDefinition group6 = group2.addOrReplaceChild("group6", CubeListBuilder.create().texOffs(1, 25).addBox(-0.6449F, 0.7953F, 15.5901F, 0.9605F, 0.5329F, 0.5329F, new CubeDeformation(0.0F)), PartPose.offset(0.1647F, -3.3435F, -1.018F));

		PartDefinition group6_r1 = group6.addOrReplaceChild("group6_r1", CubeListBuilder.create().texOffs(26, 25).addBox(-0.3791F, -0.6258F, 0.0295F, 0.6636F, 0.3506F, 0.7068F, new CubeDeformation(0.0F))
		.texOffs(1, 21).addBox(-0.451F, -2.1354F, -0.9524F, 0.8074F, 0.6459F, 1.8455F, new CubeDeformation(0.0F))
		.texOffs(18, 20).addBox(-0.514F, -2.3957F, 0.3925F, 0.9227F, 0.9301F, 1.5966F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1174F, 0.9596F, 13.7934F, -0.7854F, 0.0F, 0.0F));

		PartDefinition group6_r2 = group6.addOrReplaceChild("group6_r2", CubeListBuilder.create().texOffs(17, 24).mirror().addBox(-0.5041F, -0.6848F, -0.3862F, 0.9136F, 0.4991F, 0.6459F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1174F, 0.9596F, 13.7934F, -0.3927F, 0.0F, 0.0F));

		PartDefinition group6_r3 = group6.addOrReplaceChild("group6_r3", CubeListBuilder.create().texOffs(2, 15).addBox(-0.341F, -1.9722F, 0.9266F, 0.5767F, 0.6459F, 0.8074F, new CubeDeformation(0.0F))
		.texOffs(1, 1).mirror().addBox(-0.514F, -0.9863F, 1.6406F, 0.9227F, 1.0059F, 0.5767F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1174F, 0.9596F, 13.7934F, 0.3927F, 0.0F, 0.0F));

		PartDefinition group = group2.addOrReplaceChild("group", CubeListBuilder.create().texOffs(10, 21).addBox(-0.25F, 0.1913F, 14.6097F, 0.5F, 2.2F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(1, 22).addBox(-0.2F, 1.4913F, 16.6097F, 0.4F, 0.8F, 2.35F, new CubeDeformation(0.0F))
		.texOffs(4, 20).addBox(-0.125F, 0.5913F, 16.6097F, 0.25F, 0.9F, 1.35F, new CubeDeformation(0.0F))
		.texOffs(4, 11).addBox(-0.375F, -1.4087F, 13.7597F, 0.75F, 3.95F, 1.375F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.3206F, -0.5537F));

		PartDefinition group_r1 = group.addOrReplaceChild("group_r1", CubeListBuilder.create().texOffs(10, 27).mirror().addBox(-0.1723F, 4.6313F, -1.4449F, 0.25F, 1.35F, 0.9F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(7, 19).mirror().addBox(-0.2473F, 4.6313F, -0.5449F, 0.4F, 2.35F, 0.8F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(4, 15).addBox(-0.4098F, 1.7813F, -1.8449F, 0.725F, 1.425F, 3.94F, new CubeDeformation(0.0F))
		.texOffs(4, 22).addBox(-0.2973F, 2.6313F, -1.8449F, 0.5F, 2.0F, 2.2F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0473F, -0.0633F, 13.3291F, -0.7854F, 0.0F, 0.0F));

		PartDefinition group_r2 = group.addOrReplaceChild("group_r2", CubeListBuilder.create().texOffs(7, 22).addBox(-0.2973F, -3.4154F, -1.1213F, 0.5F, 2.0F, 2.2F, new CubeDeformation(0.0F))
		.texOffs(4, 18).addBox(-0.2473F, -5.7654F, -1.0213F, 0.4F, 2.35F, 0.8F, new CubeDeformation(0.0F))
		.texOffs(6, 27).addBox(-0.1723F, -4.7654F, -0.2213F, 0.25F, 1.35F, 0.9F, new CubeDeformation(0.0F))
		.texOffs(24, 25).addBox(-0.3973F, 1.9224F, -1.1165F, 0.7F, 0.775F, 0.75F, new CubeDeformation(0.0F))
		.texOffs(24, 25).addBox(-0.3848F, 0.0974F, 0.4835F, 0.675F, 0.775F, 0.75F, new CubeDeformation(0.0F))
		.texOffs(4, 19).addBox(-0.4098F, -1.5276F, -2.7665F, 0.725F, 1.375F, 4.1F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0473F, -0.0633F, 13.3291F, 0.3927F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		group2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}