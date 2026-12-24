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

# [START sqladmin_v1beta4_sqlsslcertsservice_insert]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def insert(project_id: str, instance_id: str) -> None:
    """Creates an SSL certificate for a Cloud SQL instance.

    Args:
        project_id: The Google Cloud project ID containing the Cloud SQL instance.
        instance_id: The Cloud SQL instance ID.
    """
    client = sqladmin_v1beta4.SqlSslCertsServiceClient(transport="rest")

    body = sqladmin_v1beta4.SslCertsInsertRequest(
        common_name=instance_id,
    )
    request = sqladmin_v1beta4.SqlSslCertsInsertRequest(
        project=str(project_id),
        instance=instance_id,
        body=body,
    )

    try:
        response = client.insert(request=request)
        print(
            "Created SSL certificate with SHA1 fingerprint: "
            f"{response.client_cert.cert_info.sha1_fingerprint}"
        )
        print(f"Common name: {response.client_cert.cert_info.common_name}")
        print(f"Create time: {response.client_cert.cert_info.create_time}")
        print(f"Operation status: {response.operation.status}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create SSL certificate for project_id={project_id!r}, "
            f"instance_id={instance_id!r}: {error}",
            file=sys.stderr,
        )
        raise


# [END sqladmin_v1beta4_sqlsslcertsservice_insert]