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

# [START geminidataanalytics_v1alpha_dataagentservice_set_iam_policy]
import sys

import google.api_core.exceptions
from google.cloud import geminidataanalytics_v1alpha
from google.iam.v1 import iam_policy_pb2, policy_pb2
from google.protobuf import field_mask_pb2

client = geminidataanalytics_v1alpha.DataAgentServiceClient()


def set_iam_policy(project_id: str, location_id: str, data_agent_id: str) -> None:
    """Sets the IAM policy for a specified DataAgent resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID (for example, 'us-central1').
        data_agent_id: The identifier of the DataAgent. It can be caller-chosen or server-generated; retrieve it from an existing DataAgent.
    """
    policy = policy_pb2.Policy(
        bindings=[
            policy_pb2.Binding(
                role="roles/viewer",
                members=[
                    f"serviceAccount:{project_id}@appspot.gserviceaccount.com"
                ],
            )
        ]
    )
    resource = (
        f"projects/{project_id}/locations/{location_id}/dataAgents/{data_agent_id}"
    )
    update_mask = field_mask_pb2.FieldMask(paths=["bindings"])

    request = iam_policy_pb2.SetIamPolicyRequest(
        resource=resource,
        policy=policy,
        update_mask=update_mask,
    )

    try:
        response = client.set_iam_policy(request=request)
        print(f"IAM policy set for resource: {resource}")
        print(f"Policy version: {response.version}")
        print(f"ETag: {response.etag}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to set IAM policy for project_id={project_id}, location_id={location_id}, data_agent_id={data_agent_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END geminidataanalytics_v1alpha_dataagentservice_set_iam_policy]