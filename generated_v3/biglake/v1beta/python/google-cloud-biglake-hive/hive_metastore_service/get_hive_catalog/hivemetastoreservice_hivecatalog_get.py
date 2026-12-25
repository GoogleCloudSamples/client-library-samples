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

# [START biglake_v1beta_hivemetastoreservice_hivecatalog_get]
import sys

import google.api_core.exceptions
from google.cloud import biglake_hive_v1beta


def get_hive_catalog(catalog_id: str, project_id: str) -> None:
    """Retrieves a Hive catalog.

    Args:
        catalog_id: The identifier of the Hive catalog to retrieve.
        project_id: The Google Cloud project ID where the Hive catalog exists.
    """
    client = biglake_hive_v1beta.HiveMetastoreServiceClient()

    name = f"projects/{project_id}/catalogs/{catalog_id}"

    request = biglake_hive_v1beta.GetHiveCatalogRequest(
        name=name,
    )

    try:
        response = client.get_hive_catalog(request=request)
        print(f"Retrieved Hive catalog: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Location URI: {response.location_uri}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: GetHiveCatalog failed for project_id={project_id}, catalog_id={catalog_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1beta_hivemetastoreservice_hivecatalog_get]