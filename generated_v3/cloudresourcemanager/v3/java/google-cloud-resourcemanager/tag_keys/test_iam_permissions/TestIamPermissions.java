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

package com.google.cloud.resourcemanager.v3;

// [START cloudresourcemanager_v3_tagkeys_test_iam_permissions]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.resourcemanager.v3.TagKeysClient;
import com.google.iam.v1.TestIamPermissionsResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class TestIamPermissions {

  public static void main(String[] args) throws Exception {
    // Provide the server-generated numeric identifier of an existing TagKey.
    String tagKeyId = "example-tag_key_id";
    testIamPermissions(tagKeyId);
  }

  public static void testIamPermissions(String tagKeyId) throws Exception {
    try (TagKeysClient client = TagKeysClient.create()) {
      List<String> permissions = Arrays.asList("resourcemanager.tagKeys.get");
      String resource = "tagKeys/" + tagKeyId;

      TestIamPermissionsResponse response = client.testIamPermissions(resource, permissions);
      System.out.println("Permissions granted: " + response.getPermissionsList());
    } catch (NotFoundException e) {
      System.err.println("Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println("Error: TestIamPermissions request failed for TagKey " + tagKeyId + ": " + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to initialize TagKeysClient: " + e.getMessage());
    }
  }
}
// [END cloudresourcemanager_v3_tagkeys_test_iam_permissions]