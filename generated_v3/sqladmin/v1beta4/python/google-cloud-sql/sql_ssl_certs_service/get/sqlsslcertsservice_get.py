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

# [START sqladmin_v1beta4_sqlsslcertsservice_get]
import sys

from google.api_core import exceptions
from google.cloud import sqladmin_v1beta4


def get(project_id: str, instance_id: str, ssl_cert_id: str) -> None:
    """Retrieves an SSL certificate for a Cloud SQL instance."""
    client = sqladmin_v1beta4.SqlSslCertsServiceClient(transport="rest")

    project_name = project_id
    request = sqladmin_v1beta4.SqlSslCertsGetRequest(
        project=project_name,
        instance=instance_id,
        sha1_fingerprint=ssl_cert_id,
    )

    try:
        response = client.get(request=request)
        print(f"Certificate ID: {response.sha1_fingerprint}")
        print(f"Common name: {response.common_name}")
        print(f"Creation time: {response.create_time}")
        print(f"Expiration time: {response.expiration_time}")
    except exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get SSL certificate {ssl_cert_id} for instance {instance_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlsslcertsservice_get]