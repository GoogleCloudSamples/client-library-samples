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

# [START websecurityscanner_v1beta_websecurityscanner_scanconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import websecurityscanner_v1beta
from google.protobuf import field_mask_pb2

client = websecurityscanner_v1beta.WebSecurityScannerClient()


def update_scan_config(project_id: str, scan_config_id: str) -> None:
    """Update a scan configuration in Google Cloud Web Security Scanner.

    Args:
        project_id: The Google Cloud project ID.
        scan_config_id: The system-generated scan configuration ID.
    """
    scan_config = websecurityscanner_v1beta.ScanConfig(
        name=f"projects/{project_id}/scanConfigs/{scan_config_id}",
        display_name="Updated Scan Config",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    request = websecurityscanner_v1beta.UpdateScanConfigRequest(
        scan_config=scan_config,
        update_mask=update_mask,
    )

    try:
        response = client.update_scan_config(request=request)
        print(f"Display Name: {response.display_name}")
        print(f"Resource Name: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to update scan config {scan_config_id} in project {project_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END websecurityscanner_v1beta_websecurityscanner_scanconfig_update]