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

package com.google.cloud.websecurityscanner.v1alpha;

// [START websecurityscanner_v1alpha_websecurityscanner_crawledurls_list]
import com.google.cloud.websecurityscanner.v1alpha.CrawledUrl;
import com.google.cloud.websecurityscanner.v1alpha.WebSecurityScannerClient;

public class ListCrawledUrls {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String scanConfigId = "example-scan-config-id";
    String scanRunId = "example-scan-run-id";
    listCrawledUrls(projectId, scanConfigId, scanRunId);
  }

  public static void listCrawledUrls(String projectId, String scanConfigId, String scanRunId) throws Exception {
    try (WebSecurityScannerClient client = WebSecurityScannerClient.create()) {
      String parent =
          String.format(
              "projects/%s/scanConfigs/%s/scanRuns/%s", projectId, scanConfigId, scanRunId);

      int count = 0;
      for (CrawledUrl crawledUrl : client.listCrawledUrls(parent).iterateAll()) {
        count++;
        System.out.printf("HTTP Method: %s\tURL: %s%n", crawledUrl.getHttpMethod(), crawledUrl.getUrl());
      }
      System.out.printf("Listed %d crawled URL(s) for %s%n", count, parent);
    }
  }
}
// [END websecurityscanner_v1alpha_websecurityscanner_crawledurls_list]