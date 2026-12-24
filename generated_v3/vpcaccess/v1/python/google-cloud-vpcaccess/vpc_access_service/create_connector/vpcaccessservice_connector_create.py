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

# [START vpcaccess_v1_vpcaccessservice_connector_create]
import sys

import google.api_core.exceptions
from google.cloud import vpcaccess_v1


def create_connector(project_id: str, location_id: str, connector_id: str) -> None:
    """Creates a Serverless VPC Access connector.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        connector_id: The caller-chosen identifier for the connector (for example, 'example-connector').
    """
    client = vpcaccess_v1.VpcAccessServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    connector = vpcaccess_v1.Connector(
        network="default",
        ip_cidr_range="10.8.0.0/28",
        min_throughput=200,
        max_throughput=300,
    )

    try:
        operation = client.create_connector(
            parent=parent,
            connector_id=connector_id,
            connector=connector,
        )
        response = operation.result()
        print(f"Created connector: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create connector {connector_id} in {parent}: {e}",
            file=sys.stderr,
        )
        raise
# [END vpcaccess_v1_vpcaccessservice_connector_create]