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

# [START appengine_v1_authorizedcertificates_authorizedcertificates_list]
import sys

import google.api_core.exceptions
from google.cloud import appengine_admin_v1


def list_authorized_certificates(project_id: str) -> None:
    """Lists authorized SSL certificates for an App Engine application.

    Args:
        project_id: The Google Cloud project ID containing the App Engine application.
    """
    client = appengine_admin_v1.AuthorizedCertificatesClient()
    parent = f"apps/{project_id}"

    request = appengine_admin_v1.ListAuthorizedCertificatesRequest(
        parent=parent,
    )

    try:
        page_result = client.list_authorized_certificates(request=request)
        found = False
        for certificate in page_result:
            found = True
            print(f"Certificate ID: {certificate.id}")
            print(f"Display Name: {certificate.display_name}")
            print(f"Resource Name: {certificate.name}")

        if not found:
            print(f"No authorized certificates found for {parent}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the App Engine application exists and the project ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListAuthorizedCertificates request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END appengine_v1_authorizedcertificates_authorizedcertificates_list]