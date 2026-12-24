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

# [START run_v2_services_set_iam_policy]
import sys

import google.api_core.exceptions
from google.cloud import run_v2
from google.iam.v1 import iam_policy_pb2, policy_pb2
from google.protobuf import field_mask_pb2

client = run_v2.ServicesClient()


def set_iam_policy(project_id: str, location_id: str, service_id: str) -> None:
    """Sets the IAM policy for a Cloud Run service.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Cloud Run service is located.
        service_id: The ID of the Cloud Run service.
    """
    resource = f"projects/{project_id}/locations/{location_id}/services/{service_id}"
    policy = policy_pb2.Policy(
        bindings=[
            policy_pb2.Binding(
                role="roles/run.invoker",
                members=[
                    f"serviceAccount:{project_id}-compute@developer.gserviceaccount.com"
                ],
            )
        ]
    )
    update_mask = field_mask_pb2.FieldMask(paths=["bindings"])

    request = iam_policy_pb2.SetIamPolicyRequest(
        resource=resource,
        policy=policy,
        update_mask=update_mask,
    )

    try:
        response = client.set_iam_policy(request=request)
        print(f"Updated IAM policy for service: {resource}")
        for binding in response.bindings:
            print(f"Role: {binding.role}, Members: {list(binding.members)}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: SetIamPolicy request failed for service {service_id} in"
            f" location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END run_v2_services_set_iam_policy]