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

package com.google.cloud.bigtable.admin.v2;

// [START bigtable_v2_bigtabletableadmin_authorizedview_create]
import com.google.bigtable.admin.v2.AuthorizedView;
import com.google.bigtable.admin.v2.CreateAuthorizedViewRequest;
import com.google.protobuf.ByteString;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateAuthorizedView {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String tableId = "example-table-id";
    String authorizedViewId = "example-authorized-view-id";
    createAuthorizedView(projectId, instanceId, tableId, authorizedViewId);
  }

  public static void createAuthorizedView(
      String projectId, String instanceId, String tableId, String authorizedViewId)
      throws IOException, ExecutionException, InterruptedException {
    BaseBigtableTableAdminSettings settings = BaseBigtableTableAdminSettings.newBuilder().build();
    try (BaseBigtableTableAdminClient client = BaseBigtableTableAdminClient.create(settings)) {
      String parent =
          String.format("projects/%s/instances/%s/tables/%s", projectId, instanceId, tableId);

      AuthorizedView.SubsetView subsetView =
          AuthorizedView.SubsetView.newBuilder()
              .addRowPrefixes(ByteString.copyFromUtf8("example-prefix#"))
              .build();

      AuthorizedView authorizedView =
          AuthorizedView.newBuilder().setSubsetView(subsetView).build();

      CreateAuthorizedViewRequest request =
          CreateAuthorizedViewRequest.newBuilder()
              .setParent(parent)
              .setAuthorizedViewId(authorizedViewId)
              .setAuthorizedView(authorizedView)
              .build();

      AuthorizedView response = client.createAuthorizedViewAsync(request).get();
      System.out.println("Created authorized view: " + response.getName());
    }
  }
}
// [END bigtable_v2_bigtabletableadmin_authorizedview_create]