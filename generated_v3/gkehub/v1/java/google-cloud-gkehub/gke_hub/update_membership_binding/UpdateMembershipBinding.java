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

package com.google.cloud.gkehub.v1;

// [START gkehub_v1_gkehub_membershipbinding_update]
import com.google.cloud.gkehub.v1.GkeHubClient;
import com.google.cloud.gkehub.v1.MembershipBinding;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateMembershipBinding {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String membershipId = "example-membership_id";
    String membershipBindingId = "example-membership_binding_id";
    updateMembershipBinding(projectId, locationId, membershipId, membershipBindingId);
  }

  public static void updateMembershipBinding(
      String projectId, String locationId, String membershipId, String membershipBindingId)
      throws Exception {
    try (GkeHubClient client = GkeHubClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/memberships/%s/bindings/%s",
              projectId, locationId, membershipId, membershipBindingId);

      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();
      MembershipBinding membershipBinding =
          MembershipBinding.newBuilder()
              .setName(name)
              .putLabels("env", "production")
              .build();

      MembershipBinding response =
          client.updateMembershipBindingAsync(membershipBinding, updateMask).get();

      System.out.println("Updated membership binding: " + response.getName());
    }
  }
}
// [END gkehub_v1_gkehub_membershipbinding_update]