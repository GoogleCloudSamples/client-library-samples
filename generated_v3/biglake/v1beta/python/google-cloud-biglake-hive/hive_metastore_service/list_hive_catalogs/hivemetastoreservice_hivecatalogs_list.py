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

# [START biglake_v1beta_hivemetastoreservice_hivecatalogs_list]
import sys

import google.api_core.exceptions
from google.cloud import biglake_hive_v1beta


def list_hive_catalogs(project_id: str) -> None:
    """Lists Hive catalogs in a project.

    Args:
        project_id: The Google Cloud project ID.
    """
    client = biglake_hive_v1beta.HiveMetastoreServiceClient()

    parent = f"projects/{project_id}"

    request = biglake_hive_v1beta.ListHiveCatalogsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_hive_catalogs(request=request)
        for hive_catalog in page_result:
            print(f"Catalog name: {hive_catalog.name}")
            if hive_catalog.create_time:
                print(f"Creation date: {hive_catalog.create_time}")
            if hive_catalog.location_uri:
                print(f"Location URI: {hive_catalog.location_uri}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list Hive catalogs for project_id={project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1beta_hivemetastoreservice_hivecatalogs_list]