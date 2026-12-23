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

# [START datalineage_v1_lineage_links_search]
import sys

from google.api_core import exceptions
from google.cloud import datacatalog_lineage_v1


def search_links(project_id: str, location_id: str) -> None:
    """Searches lineage links for an entity in a given project and location.

    Args:
        project_id: The Google Cloud project ID used for billing, quota, and link search scoping.
        location_id: The Google Cloud region or location ID.
    """
    client = datacatalog_lineage_v1.LineageClient()
    parent = f"projects/{project_id}/locations/{location_id}"

    source_entity = datacatalog_lineage_v1.EntityReference(
        fully_qualified_name="bigquery:example-project-id.example_dataset.example_table"
    )
    request = datacatalog_lineage_v1.SearchLinksRequest(
        parent=parent,
        source=source_entity,
    )

    try:
        response = client.search_links(request=request)
        link_count = 0
        for link in response:
            link_count += 1
            print(f"Link name: {link.name}")
            print(f"Source: {link.source.fully_qualified_name}")
            print(f"Target: {link.target.fully_qualified_name}")
        print(f"Total links found: {link_count}")
    except exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to search lineage links for project_id={project_id} location_id={location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END datalineage_v1_lineage_links_search]