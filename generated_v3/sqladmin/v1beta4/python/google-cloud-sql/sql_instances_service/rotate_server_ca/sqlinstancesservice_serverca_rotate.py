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

# [START sqladmin_v1beta4_sqlinstancesservice_rotate_server_ca]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def rotate_server_ca(project_id: str, instance_id: str) -> None:
    """Rotates the server certificate authority for a Cloud SQL instance.

    Args:
        project_id: The Google Cloud project ID of the project that contains the Cloud SQL instance.
        instance_id: The Cloud SQL instance ID. This does not include the project ID.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    body = sqladmin_v1beta4.InstancesRotateServerCaRequest(
        rotate_server_ca_context=sqladmin_v1beta4.RotateServerCaContext()
    )

    project_name = project_id
    request = sqladmin_v1beta4.SqlInstancesRotateServerCaRequest(
        project=project_name,
        instance=instance_id,
        body=body,
    )

    try:
        operation = client.rotate_server_ca(request=request)
        print(f"Server CA rotation initiated. Operation name: {operation.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to rotate server CA for project={project_name} instance={instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_rotate_server_ca]