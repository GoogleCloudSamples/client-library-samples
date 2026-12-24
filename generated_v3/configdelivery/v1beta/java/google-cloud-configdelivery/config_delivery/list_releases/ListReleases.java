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

package com.google.cloud.configdelivery.v1beta;

// [START configdelivery_v1beta_configdelivery_releases_list]
import com.google.cloud.configdelivery.v1beta.ConfigDeliveryClient;
import com.google.cloud.configdelivery.v1beta.ConfigDeliverySettings;
import com.google.cloud.configdelivery.v1beta.ListReleasesRequest;
import com.google.cloud.configdelivery.v1beta.Release;
import java.time.Instant;

public class ListReleases {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String resourceBundleId = "example-resource-bundle-id";
    listReleases(projectId, locationId, resourceBundleId);
  }

  /** Lists releases for a Config Delivery resource bundle in the given project and location. */
  public static void listReleases(String projectId, String locationId, String resourceBundleId)
      throws Exception {
    ConfigDeliverySettings settings = ConfigDeliverySettings.newHttpJsonBuilder().build();
    try (ConfigDeliveryClient client = ConfigDeliveryClient.create(settings)) {
      String parent =
          String.format(
              "projects/%s/locations/%s/resourceBundles/%s",
              projectId, locationId, resourceBundleId);

      ListReleasesRequest request = ListReleasesRequest.newBuilder().setParent(parent).build();

      for (Release release : client.listReleases(request).iterateAll()) {
        System.out.println("Release ID: " + release.getName());
        if (release.hasCreateTime()) {
          Instant createTime =
              Instant.ofEpochSecond(
                  release.getCreateTime().getSeconds(), release.getCreateTime().getNanos());
          System.out.println("Creation Date: " + createTime);
        }
        System.out.println("Lifecycle: " + release.getLifecycle());
        System.out.println("Version: " + release.getVersion());
      }
    }
  }
}
// [END configdelivery_v1beta_configdelivery_releases_list]