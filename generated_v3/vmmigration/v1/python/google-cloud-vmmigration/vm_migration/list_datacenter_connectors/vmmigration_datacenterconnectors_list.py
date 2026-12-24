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

# [START vmmigration_v1_vmmigration_datacenterconnectors_list]
import sys

import google.api_core.exceptions
from google.cloud import vmmigration_v1


def list_datacenter_connectors(
    project_id: str, location_id: str, source_id: str
) -> None:
    """Lists datacenter connectors for a migration source.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the source is located.
        source_id: The identifier of the Source resource containing the datacenter connectors.
    """
    client = vmmigration_v1.VmMigrationClient()

    parent = f"projects/{project_id}/locations/{location_id}/sources/{source_id}"

    request = vmmigration_v1.ListDatacenterConnectorsRequest(
        parent=parent,
    )

    try:
        response = client.list_datacenter_connectors(request=request)
        count = 0
        for connector in response:
            count += 1
            print(f"Connector name: {connector.name}")
            print(f"State: {connector.state.name}")
            print(f"Version: {connector.version}")
        if count == 0:
            print("No datacenter connectors found.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the migration source exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListDatacenterConnectors request failed for source {source_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END vmmigration_v1_vmmigration_datacenterconnectors_list]