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

# [START sqladmin_v1beta4_sqlinstancesservice_add_entra_id_certificate]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def add_entra_id_certificate(project: str, instance_id: str) -> None:
    """Adds a Microsoft Entra ID certificate to a Cloud SQL for SQL Server instance.

    Args:
        project: Google Cloud project identifier.
        instance_id: Identifier of the Cloud SQL instance.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    try:
        request = sqladmin_v1beta4.SqlInstancesAddEntraIdCertificateRequest(
            project=project,
            instance=instance_id,
        )
        operation = client.add_entra_id_certificate(request=request)
        print(f"Resource ID: {operation.name}")
        print(f"Operation Status: {operation.status}")
        print(f"Operation Type: {operation.operation_type}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to add Entra ID certificate for project={project} instance_id={instance_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_add_entra_id_certificate]