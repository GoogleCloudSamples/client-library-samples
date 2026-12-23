# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START websecurityscanner_v1beta_websecurityscanner_scanconfig_create]
import sys

import google.api_core.exceptions
from google.cloud import websecurityscanner_v1beta


def create_scan_config(project_id: str) -> None:
    """Creates a scan configuration for Web Security Scanner.

    Args:
        project_id: The Google Cloud project ID.
    """
    client = websecurityscanner_v1beta.WebSecurityScannerClient()

    parent = f"projects/{project_id}"
    scan_config = websecurityscanner_v1beta.ScanConfig(
        display_name="example-scan-config",
        starting_urls=[f"http://{project_id}.appspot.com"],
        target_platforms=[
            websecurityscanner_v1beta.ScanConfig.TargetPlatform.APP_ENGINE
        ],
    )

    try:
        response = client.create_scan_config(
            parent=parent,
            scan_config=scan_config,
        )
        print(f"Created scan configuration: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Max QPS: {response.max_qps}")
        print(f"Starting URLs: {list(response.starting_urls)}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create scan config in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END websecurityscanner_v1beta_websecurityscanner_scanconfig_create]