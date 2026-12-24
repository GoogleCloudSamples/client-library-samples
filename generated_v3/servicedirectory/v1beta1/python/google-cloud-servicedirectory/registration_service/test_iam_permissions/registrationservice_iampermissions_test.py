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

# [START servicedirectory_v1beta1_registrationservice_test_iam_permissions]
import sys

import google.api_core.exceptions
from google.cloud import servicedirectory_v1beta1
from google.iam.v1 import iam_policy_pb2

client = servicedirectory_v1beta1.RegistrationServiceClient()


def test_iam_permissions(project_id: str, location_id: str, namespace_id: str) -> None:
    """Tests IAM permissions for a Service Directory namespace.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        namespace_id: The ID of the Service Directory namespace.
    """
    permissions = [
        "servicedirectory.namespaces.get",
        "servicedirectory.namespaces.update",
    ]
    resource = (
        f"projects/{project_id}/locations/{location_id}/namespaces/{namespace_id}"
    )
    request = iam_policy_pb2.TestIamPermissionsRequest(
        resource=resource,
        permissions=permissions,
    )

    try:
        response = client.test_iam_permissions(request=request)
        print(f"Granted permissions: {response.permissions}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to test IAM permissions for project_id={project_id}, "
            f"location_id={location_id}, namespace_id={namespace_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END servicedirectory_v1beta1_registrationservice_test_iam_permissions]