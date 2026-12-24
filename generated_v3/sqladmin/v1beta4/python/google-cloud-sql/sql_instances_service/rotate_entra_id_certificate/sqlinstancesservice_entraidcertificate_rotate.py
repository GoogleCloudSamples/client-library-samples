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

# [START sqladmin_v1beta4_sqlinstancesservice_rotate_entra_id_certificate]
import sys
import time

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def rotate_entra_id_certificate(project: str, instance_id: str) -> None:
    """Rotates the Entra ID certificate for a Cloud SQL instance.

    Args:
        project: The Google Cloud project ID.
        instance_id: The Cloud SQL instance ID.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")
    operations_client = sqladmin_v1beta4.SqlOperationsServiceClient(transport="rest")

    # Leave next_version empty to rotate to the most recently added certificate version.
    body = sqladmin_v1beta4.InstancesRotateEntraIdCertificateRequest(
        rotate_entra_id_certificate_context=sqladmin_v1beta4.RotateEntraIdCertificateContext()
    )

    request = sqladmin_v1beta4.SqlInstancesRotateEntraIdCertificateRequest(
        project=project,
        instance=instance_id,
        body=body,
    )

    try:
        operation = client.rotate_entra_id_certificate(request=request)
        while operation.status != sqladmin_v1beta4.Operation.SqlOperationStatus.DONE:
            time.sleep(5)
            operation = operations_client.get(
                request=sqladmin_v1beta4.SqlOperationsGetRequest(
                    project=project,
                    operation=operation.name,
                )
            )
        if operation.error and operation.error.errors:
            messages = "; ".join(err.message for err in operation.error.errors)
            raise RuntimeError(f"Operation {operation.name} failed: {messages}")
        print(f"Instance ID: {instance_id}")
        print(f"Operation name: {operation.name}")
        print(f"Operation status: {operation.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: rotate_entra_id_certificate failed for project={project} instance_id={instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_rotate_entra_id_certificate]