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

// [START recaptchaenterprise_v1_recaptchaenterpriseservice_ipoverrides_list]
import com.google.cloud.recaptchaenterprise.v1.RecaptchaEnterpriseServiceClient;
import com.google.recaptchaenterprise.v1.IpOverrideData;
import com.google.recaptchaenterprise.v1.KeyName;
import java.io.IOException;

public class ListIpOverrides {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project_id";
    String keyId = "example-key_id";
    listIpOverrides(projectId, keyId);
  }

  public static void listIpOverrides(String projectId, String keyId) throws IOException {
    try (RecaptchaEnterpriseServiceClient client = RecaptchaEnterpriseServiceClient.create()) {
      // Construct the parent key resource name.
      String parent = KeyName.of(projectId, keyId).toString();

      for (IpOverrideData ipOverride : client.listIpOverrides(parent).iterateAll()) {
        System.out.printf(
            "IP: %s, Override type: %s%n", ipOverride.getIp(), ipOverride.getOverrideType());
      }
    }
  }
}
// [END recaptchaenterprise_v1_recaptchaenterpriseservice_ipoverrides_list]