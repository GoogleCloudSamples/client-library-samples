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

# [START geminidataanalytics_v1beta_dataagentservice_iampolicy_get]
import sys

import google.api_core.exceptions
from google.cloud import geminidataanalytics_v1beta
from google.iam.v1 import iam_policy_pb2

client = geminidataanalytics_v1beta.DataAgentServiceClient()


def get_iam_policy(project_id: str, location_id: str, data_agent_id: str) -> None:
    """Retrieves the IAM policy for a DataAgent resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global').
        data_agent_id: The identifier of the DataAgent.
    """
    resource = (
        f"projects/{project_id}/locations/{location_id}/dataAgents/{data_agent_id}"
    )

    request = iam_policy_pb2.GetIamPolicyRequest(
        resource=resource,
    )

    try:
        policy = client.get_iam_policy(request=request)
        print(f"Retrieved IAM policy for {resource}:")
        print(f"Version: {policy.version}")
        for binding in policy.bindings:
            members = ", ".join(binding.members)
            print(f"Role: {binding.role}, Members: {members}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve IAM policy for project={project_id} "
            f"location={location_id} data_agent={data_agent_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END geminidataanalytics_v1beta_dataagentservice_iampolicy_get]