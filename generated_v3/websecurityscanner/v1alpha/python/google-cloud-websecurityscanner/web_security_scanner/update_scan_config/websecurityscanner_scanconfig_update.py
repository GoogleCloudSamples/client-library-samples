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

# [START websecurityscanner_v1alpha_websecurityscanner_scanconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import websecurityscanner_v1alpha
from google.protobuf import field_mask_pb2

client = websecurityscanner_v1alpha.WebSecurityScannerClient()


def update_scan_config(project_id: str, scan_config_id: str) -> None:
    """Updates a Web Security Scanner scan configuration.

    Args:
        project_id: The Google Cloud project ID.
        scan_config_id: The server-generated ID of the ScanConfig to update.
    """
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])
    scan_config = websecurityscanner_v1alpha.ScanConfig(
        name=f"projects/{project_id}/scanConfigs/{scan_config_id}",
        display_name="Updated Scan Configuration",
    )

    try:
        response = client.update_scan_config(
            scan_config=scan_config,
            update_mask=update_mask,
        )
        print(f"Updated scan config: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateScanConfig request failed for scan config {scan_config_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END websecurityscanner_v1alpha_websecurityscanner_scanconfig_update]