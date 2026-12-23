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

# [START bigqueryconnection_v1_connectionservice_set_iam_policy]
import sys

import google.api_core.exceptions
import google.auth
import google.auth.transport.requests
from google.cloud import bigquery_connection_v1


def set_iam_policy(project_id: str, location_id: str, connection_id: str) -> None:
    """Sets the IAM policy for a BigQuery connection.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the BigQuery connection.
        connection_id: The ID of the BigQuery connection.
    """
    client = bigquery_connection_v1.ConnectionServiceClient()

    resource = (
        f"projects/{project_id}/locations/{location_id}/connections/{connection_id}"
    )

    try:
        # Retrieve the existing IAM policy to preserve the etag
        policy = client.get_iam_policy(request={"resource": resource})

        # Locate an existing member to grant the Connection User role
        member_identity = None
        for existing_binding in policy.bindings:
            if existing_binding.members:
                member_identity = existing_binding.members[0]
                break

        if not member_identity:
            credentials, _ = google.auth.default()
            email = getattr(credentials, "service_account_email", None)
            if email == "default" or not email:
                credentials.refresh(google.auth.transport.requests.Request())
                email = getattr(credentials, "service_account_email", None)
            if email and email != "default":
                member_identity = f"serviceAccount:{email}"

        if not member_identity:
            connection = client.get_connection(name=resource)
            sa_id = (
                connection.cloud_resource.service_account_id
                or connection.cloud_sql.service_account_id
            )
            if sa_id:
                member_identity = f"serviceAccount:{sa_id}"

        if not member_identity:
            raise ValueError(
                f"Unable to determine a permitted IAM member for {resource}"
            )

        # Add a binding granting the Connection User role
        binding = policy.bindings.add()
        binding.role = "roles/bigquery.connectionUser"
        binding.members.append(member_identity)

        # Apply the updated policy
        response = client.set_iam_policy(
            request={
                "resource": resource,
                "policy": policy,
            }
        )

        print(f"Set IAM policy successfully for resource: {resource}")
        print(f"Updated policy etag: {response.etag}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to set IAM policy for project_id={project_id}, "
            f"location_id={location_id}, connection_id={connection_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END bigqueryconnection_v1_connectionservice_set_iam_policy]