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

# [START networkmanagement_v1_vpcflowlogsservice_vpcflowlogsconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import network_management_v1

client = network_management_v1.VpcFlowLogsServiceClient()


def get_vpc_flow_logs_config(
    project_id: str, vpc_flow_logs_config_id: str, location_id: str
) -> None:
    """Retrieve an existing VPC Flow Logs configuration.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        vpc_flow_logs_config_id: ID of the VPC Flow Logs configuration (for example, 'example-vpc-flow-logs-config-id').
        location_id: The Google Cloud location ID (VPC Flow Logs configurations are global; use 'global').
    """
    name = f"projects/{project_id}/locations/{location_id}/vpcFlowLogsConfigs/{vpc_flow_logs_config_id}"

    request = network_management_v1.GetVpcFlowLogsConfigRequest(
        name=name,
    )

    try:
        response = client.get_vpc_flow_logs_config(request=request)
        print(f"Retrieved configuration: {response.name}")
        print(f"State: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve configuration '{vpc_flow_logs_config_id}' in project '{project_id}' location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END networkmanagement_v1_vpcflowlogsservice_vpcflowlogsconfig_get]