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

# [START dataplex_v1_datascanservice_datascan_delete]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.DataScanServiceClient()


def delete_data_scan(project_id: str, location_id: str, data_scan_id: str) -> None:
    """Deletes an existing DataScan resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        data_scan_id: The identifier of the DataScan to delete (for example, 'example-datascan-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/dataScans/{data_scan_id}"

    try:
        # DeleteDataScan is a long-running operation; initiate and wait for completion
        operation = client.delete_data_scan(name=name)
        print(f"Waiting for operation to complete: {operation.operation.name}")

        operation.result()
        print(f"Deleted data scan: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete DataScan '{data_scan_id}' in project '{project_id}' "
            f"and location '{location_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_datascanservice_datascan_delete]