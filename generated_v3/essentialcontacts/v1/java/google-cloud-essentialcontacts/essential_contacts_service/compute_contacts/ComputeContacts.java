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

package com.google.cloud.essentialcontacts.v1;

// [START essentialcontacts_v1_essentialcontactsservice_compute_contacts]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.essentialcontacts.v1.ComputeContactsRequest;
import com.google.cloud.essentialcontacts.v1.Contact;
import com.google.cloud.essentialcontacts.v1.EssentialContactsServiceClient;
import com.google.cloud.essentialcontacts.v1.NotificationCategory;
import java.util.Arrays;

public class ComputeContacts {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    computeContacts(projectId);
  }

  public static void computeContacts(String projectId) throws Exception {
    try (EssentialContactsServiceClient client = EssentialContactsServiceClient.create()) {
      String parent = "projects/" + projectId;
      NotificationCategory[] notificationCategories =
          new NotificationCategory[] {NotificationCategory.ALL};

      ComputeContactsRequest request =
          ComputeContactsRequest.newBuilder()
              .setParent(parent)
              .addAllNotificationCategories(Arrays.asList(notificationCategories))
              .build();

      for (Contact contact : client.computeContacts(request).iterateAll()) {
        System.out.println("Contact: " + contact.getName());
        System.out.println("Email: " + contact.getEmail());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ComputeContacts request failed for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END essentialcontacts_v1_essentialcontactsservice_compute_contacts]