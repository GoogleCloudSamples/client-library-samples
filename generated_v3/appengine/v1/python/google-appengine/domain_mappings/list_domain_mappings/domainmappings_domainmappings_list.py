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

# [START appengine_v1_domainmappings_domainmappings_list]
import sys

import google.api_core.exceptions
from google.cloud import appengine_admin_v1


def list_domain_mappings(project_id: str) -> None:
    """Lists domain mappings for an App Engine application.

    Args:
        project_id: The Google Cloud project ID hosting the App Engine application.
    """
    client = appengine_admin_v1.DomainMappingsClient()

    parent = f"apps/{project_id}"

    request = appengine_admin_v1.ListDomainMappingsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_domain_mappings(request=request)
        has_mappings = False
        for domain_mapping in page_result:
            has_mappings = True
            print(f"Domain mapping ID: {domain_mapping.id}")
            print(f"Resource name: {domain_mapping.name}")

        if not has_mappings:
            print(f"No domain mappings found for {parent}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the App Engine application exists: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListDomainMappings request failed for parent {parent} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END appengine_v1_domainmappings_domainmappings_list]