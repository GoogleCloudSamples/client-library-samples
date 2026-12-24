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

# [START bigquerydatapolicy_v2_datapolicyservice_set_iam_policy]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_datapolicies_v2
from google.iam.v1 import policy_pb2
from google.protobuf import field_mask_pb2

client = bigquery_datapolicies_v2.DataPolicyServiceClient()


def set_iam_policy(project_id: str, location_id: str, data_policy_id: str) -> None:
    """Use the set_iam_policy method

    Args:
        project_id: Google Cloud project ID.
        location_id: Google Cloud location/region ID.
        data_policy_id: User-assigned ID of the data policy.
    """
    try:
        resource = (
            f"projects/{project_id}/locations/{location_id}/dataPolicies/{data_policy_id}"
        )

        # Retrieve the existing policy to preserve the etag and avoid race conditions.
        policy = client.get_iam_policy(request={"resource": resource})

        # Add or update role bindings while maintaining the current etag.
        binding = policy_pb2.Binding(
            role="roles/viewer",
            members=[
                f"serviceAccount:example-service-account@{project_id}.iam.gserviceaccount.com"
            ],
        )
        policy.bindings.append(binding)

        update_mask = field_mask_pb2.FieldMask(paths=["bindings"])

        response = client.set_iam_policy(
            request={
                "resource": resource,
                "policy": policy,
                "update_mask": update_mask,
            }
        )

        print(f"Set IAM policy for resource: {resource}")
        print(f"Policy version: {response.version}")
        print(f"Policy etag: {response.etag!r}")
        for policy_binding in response.bindings:
            print(
                f"Role: {policy_binding.role}, Members: {list(policy_binding.members)}"
            )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: set_iam_policy failed for project_id={project_id} "
            f"location_id={location_id} data_policy_id={data_policy_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END bigquerydatapolicy_v2_datapolicyservice_set_iam_policy]