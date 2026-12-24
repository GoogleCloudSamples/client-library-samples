// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.bigtable.v2;

// [START bigtable_v2_bigtabletableadmin_schemabundle_create]
import com.google.bigtable.admin.v2.CreateSchemaBundleRequest;
import com.google.bigtable.admin.v2.ProtoSchema;
import com.google.bigtable.admin.v2.SchemaBundle;
import com.google.cloud.bigtable.admin.v2.BaseBigtableTableAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminClient;
import com.google.protobuf.DescriptorProtos;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateSchemaBundle {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String tableId = "example-table-id";
    String schemaBundleId = "example-schema-bundle-id";
    createSchemaBundle(projectId, instanceId, tableId, schemaBundleId);
  }

  /** Creates a schema bundle in the specified Bigtable table. */
  public static void createSchemaBundle(
      String projectId, String instanceId, String tableId, String schemaBundleId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (BigtableTableAdminClient adminClient =
        BigtableTableAdminClient.create(projectId, instanceId)) {
      BaseBigtableTableAdminClient client = adminClient.getBaseClient();
      String parent =
          String.format("projects/%s/instances/%s/tables/%s", projectId, instanceId, tableId);

      DescriptorProtos.FileDescriptorProto fileDescriptorProto =
          DescriptorProtos.FileDescriptorProto.newBuilder()
              .setName("example.proto")
              .setSyntax("proto3")
              .addMessageType(
                  DescriptorProtos.DescriptorProto.newBuilder()
                      .setName("ExampleRecord")
                      .addField(
                          DescriptorProtos.FieldDescriptorProto.newBuilder()
                              .setName("id")
                              .setNumber(1)
                              .setLabel(
                                  DescriptorProtos.FieldDescriptorProto.Label.LABEL_OPTIONAL)
                              .setType(DescriptorProtos.FieldDescriptorProto.Type.TYPE_STRING)
                              .build())
                      .build())
              .build();

      DescriptorProtos.FileDescriptorSet fileDescriptorSet =
          DescriptorProtos.FileDescriptorSet.newBuilder().addFile(fileDescriptorProto).build();

      ProtoSchema protoSchema =
          ProtoSchema.newBuilder().setProtoDescriptors(fileDescriptorSet.toByteString()).build();

      SchemaBundle schemaBundle = SchemaBundle.newBuilder().setProtoSchema(protoSchema).build();

      CreateSchemaBundleRequest request =
          CreateSchemaBundleRequest.newBuilder()
              .setParent(parent)
              .setSchemaBundleId(schemaBundleId)
              .setSchemaBundle(schemaBundle)
              .build();

      SchemaBundle response = client.createSchemaBundleAsync(request).get(5, TimeUnit.MINUTES);
      System.out.println("Created schema bundle: " + response.getName());
    }
  }
}
// [END bigtable_v2_bigtabletableadmin_schemabundle_create]