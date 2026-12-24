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

# [START sqladmin_v1beta4_sqlsslcertsservice_delete]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def delete(project_id: str, instance_id: str, ssl_cert_id: str) -> None:
    """Deletes an SSL certificate from a Cloud SQL instance.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The Cloud SQL instance ID.
        ssl_cert_id: The SHA-1 fingerprint identifying the SSL certificate to delete.
    """
    client = sqladmin_v1beta4.SqlSslCertsServiceClient(transport="rest")

    try:
        operation = client.delete(
            request={
                "project": project_id,
                "instance": instance_id,
                "sha1_fingerprint": ssl_cert_id,
            }
        )
        print(f"Operation name: {operation.name}")
        print(f"Operation status: {operation.status}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete SSL certificate {ssl_cert_id} for instance {instance_id} in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlsslcertsservice_delete]