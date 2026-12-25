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

# [START cloudresourcemanager_v3_organizations_organizations_search]
import sys

from google.api_core import exceptions
from google.cloud import resourcemanager_v3


def search_organizations() -> None:
    """Searches for organizations accessible to the caller."""
    client = resourcemanager_v3.OrganizationsClient()

    # An empty string searches and returns all accessible organizations without filtering.
    query = ""

    try:
        request = resourcemanager_v3.SearchOrganizationsRequest(query=query)
        response = client.search_organizations(request=request)

        found = False
        for organization in response:
            print(f"Organization: {organization.name} (Display Name: {organization.display_name})")
            found = True

        if not found:
            print("No organizations found.")
    except exceptions.GoogleAPICallError as e:
        print(f"Error: SearchOrganizations request failed: {e}", file=sys.stderr)
# [END cloudresourcemanager_v3_organizations_organizations_search]