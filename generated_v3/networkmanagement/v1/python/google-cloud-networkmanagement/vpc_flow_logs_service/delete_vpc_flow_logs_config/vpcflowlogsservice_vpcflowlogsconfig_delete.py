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

# [START networkmanagement_v1_vpcflowlogsservice_vpcflowlogsconfig_delete]
import sys

import google.api_core.exceptions
from google.cloud import network_management_v1

client = network_management_v1.VpcFlowLogsServiceClient()


def delete_vpc_flow_logs_config(project_id: str, vpc_flow_logs_config_id: str) -> None:
    """Deletes a VPC Flow Logs configuration.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        vpc_flow_logs_config_id: The caller-chosen ID of the VpcFlowLogsConfig to delete (for example, 'example-vpcflowlogsconfig-id').
    """
    name = f"projects/{project_id}/locations/global/vpcFlowLogsConfigs/{vpc_flow_logs_config_id}"

    try:
        operation = client.delete_vpc_flow_logs_config(name=name)
        operation.result()
        print(f"Deleted VPC Flow Logs configuration: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete VPC Flow Logs configuration {vpc_flow_logs_config_id} in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networkmanagement_v1_vpcflowlogsservice_vpcflowlogsconfig_delete]