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

# [START vpcaccess_v1_vpcaccessservice_connectors_list]
import sys

import google.api_core.exceptions
from google.cloud import vpcaccess_v1

client = vpcaccess_v1.VpcAccessServiceClient()


def list_connectors(project_id: str, location_id: str) -> None:
    """Lists Serverless VPC Access connectors in a specified location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    request = vpcaccess_v1.ListConnectorsRequest(parent=parent)

    try:
        response = client.list_connectors(request=request)
        for connector in response:
            print(f"Connector: {connector.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListConnectors request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END vpcaccess_v1_vpcaccessservice_connectors_list]