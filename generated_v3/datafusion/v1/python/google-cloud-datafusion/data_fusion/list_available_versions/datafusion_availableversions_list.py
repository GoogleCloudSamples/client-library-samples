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

# [START datafusion_v1_datafusion_availableversions_list]
import sys

import google.api_core.exceptions
from google.cloud import data_fusion_v1

client = data_fusion_v1.DataFusionClient()


def list_available_versions(project_id: str, location_id: str) -> None:
    """Lists available Cloud Data Fusion versions in a specified location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        request = data_fusion_v1.ListAvailableVersionsRequest(parent=parent)
        response = client.list_available_versions(request=request)

        for version in response:
            print(f"Version: {version.version_number}")
    except google.api_core.exceptions.NotFound as e:
        print(f"Error: Check that the location exists and is valid: {e}", file=sys.stderr)
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListAvailableVersions request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END datafusion_v1_datafusion_availableversions_list]