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

# [START vpcaccess_v1_vpcaccessservice_connector_get]
import sys

import google.api_core.exceptions
from google.cloud import vpcaccess_v1

client = vpcaccess_v1.VpcAccessServiceClient()


def get_connector(project_id: str, location_id: str, connector_id: str) -> None:
    """Retrieves details of a Serverless VPC Access connector.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the connector is located.
        connector_id: The ID of the Serverless VPC Access connector to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/connectors/{connector_id}"

    request = vpcaccess_v1.GetConnectorRequest(
        name=name,
    )

    try:
        response = client.get_connector(request=request)
        print(f"Connector retrieved: {response.name}")
        print(f"IP CIDR range: {response.ip_cidr_range}")
        print(f"Network: {response.network}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"error: connector not found for project_id={project_id} "
            f"location_id={location_id} connector_id={connector_id}: {e.message}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get connector for project_id={project_id} "
            f"location_id={location_id} connector_id={connector_id}: {e.message}",
            file=sys.stderr,
        )
        raise
# [END vpcaccess_v1_vpcaccessservice_connector_get]