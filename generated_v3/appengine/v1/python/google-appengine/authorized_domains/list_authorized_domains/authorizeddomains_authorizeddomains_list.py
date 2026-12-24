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

# [START appengine_v1_authorizeddomains_authorizeddomains_list]
import sys

import google.api_core.exceptions
from google.cloud import appengine_admin_v1


def list_authorized_domains(project_id: str) -> None:
    """Lists domains authorized for use by an App Engine application.

    Args:
        project_id: The Google Cloud project ID hosting the App Engine application.
    """
    client = appengine_admin_v1.AuthorizedDomainsClient()

    parent = f"apps/{project_id}"

    request = appengine_admin_v1.ListAuthorizedDomainsRequest(
        parent=parent,
    )

    try:
        response = client.list_authorized_domains(request=request)
        found_domains = False
        for domain in response:
            print(f"Domain ID: {domain.id}")
            print(f"Resource name: {domain.name}")
            found_domains = True

        if not found_domains:
            print(f"No authorized domains found for project {project_id}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify the application exists and the project ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListAuthorizedDomains request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END appengine_v1_authorizeddomains_authorizeddomains_list]