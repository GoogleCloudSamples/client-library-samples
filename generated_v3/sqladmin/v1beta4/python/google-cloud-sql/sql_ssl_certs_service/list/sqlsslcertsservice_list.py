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

# [START sqladmin_v1beta4_sqlsslcertsservice_list]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def list(project_id: str, instance_id: str) -> None:
    """Lists SSL certificates for a Cloud SQL instance."""
    client = sqladmin_v1beta4.SqlSslCertsServiceClient(transport="rest")

    request = sqladmin_v1beta4.SqlSslCertsListRequest(
        project=str(project_id),
        instance=instance_id,
    )

    try:
        response = client.list(request=request)
        for cert in response.items:
            print(f"SHA-1 fingerprint: {cert.sha1_fingerprint}")
            print(f"Common name: {cert.common_name}")
            print(f"Create time: {cert.create_time}")
            print(f"Certificate serial number: {cert.cert_serial_number}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list SSL certificates for project={project_id}, instance={instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlsslcertsservice_list]