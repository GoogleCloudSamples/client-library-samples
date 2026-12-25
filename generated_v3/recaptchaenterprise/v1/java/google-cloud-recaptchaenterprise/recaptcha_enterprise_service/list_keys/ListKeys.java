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

package com.google.cloud.recaptchaenterprise.v1;

// [START recaptchaenterprise_v1_recaptchaenterpriseservice_keys_list]
import com.google.cloud.recaptchaenterprise.v1.RecaptchaEnterpriseServiceClient;
import com.google.recaptchaenterprise.v1.Key;

public class ListKeys {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    listKeys(projectId);
  }

  public static void listKeys(String projectId) throws Exception {
    try (RecaptchaEnterpriseServiceClient client = RecaptchaEnterpriseServiceClient.create()) {
      String parent = "projects/" + projectId;

      for (Key key : client.listKeys(parent).iterateAll()) {
        System.out.println("Key name: " + key.getName());
        System.out.println("Display name: " + key.getDisplayName());
      }
    }
  }
}
// [END recaptchaenterprise_v1_recaptchaenterpriseservice_keys_list]