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

package com.google.cloud.memorystore.v1beta;

// [START memorystore_v1beta_memorystore_backups_list]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.memorystore.v1beta.Backup;
import com.google.cloud.memorystore.v1beta.MemorystoreClient;
import java.io.IOException;

public class ListBackups {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String backupCollectionId = "example-backup-collection-id";
    listBackups(projectId, locationId, backupCollectionId);
  }

  public static void listBackups(
      String projectId, String locationId, String backupCollectionId) throws Exception {
    try (MemorystoreClient client = MemorystoreClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/backupCollections/%s",
              projectId, locationId, backupCollectionId);

      for (Backup backup : client.listBackups(parent).iterateAll()) {
        System.out.println("Backup name: " + backup.getName());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the backup collection exists and the identifier is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListBackups request failed for backup collection %s in location %s and"
                  + " project %s: %s",
              backupCollectionId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to initialize Memorystore client for project %s and location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END memorystore_v1beta_memorystore_backups_list]