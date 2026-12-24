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

// [START bigtable_v2_bigtabletableadmin_authorizedview_update]
import com.google.bigtable.admin.v2.AuthorizedView;
import com.google.bigtable.admin.v2.AuthorizedViewName;
import com.google.cloud.bigtable.admin.v2.BaseBigtableTableAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateAuthorizedView {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String tableId = "example-table-id";
    String authorizedViewId = "example-authorized-view-id";
    updateAuthorizedView(projectId, instanceId, tableId, authorizedViewId);
  }

  /** Updates a Bigtable authorized view to enable deletion protection. */
  public static void updateAuthorizedView(
      String projectId, String instanceId, String tableId, String authorizedViewId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (BigtableTableAdminClient adminClient =
        BigtableTableAdminClient.create(projectId, instanceId)) {
      BaseBigtableTableAdminClient client = adminClient.getBaseClient();
      AuthorizedView authorizedView =
          AuthorizedView.newBuilder()
              .setName(
                  AuthorizedViewName.of(projectId, instanceId, tableId, authorizedViewId).toString())
              .setDeletionProtection(true)
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("deletion_protection").build();

      // UpdateAuthorizedView is a long-running operation; block until completion.
      AuthorizedView response =
          client.updateAuthorizedViewAsync(authorizedView, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Updated authorized view: " + response.getName());
    }
  }
}
// [END bigtable_v2_bigtabletableadmin_authorizedview_update]