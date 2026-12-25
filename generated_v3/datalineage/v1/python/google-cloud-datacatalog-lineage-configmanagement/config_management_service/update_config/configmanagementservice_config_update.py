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

# [START datalineage_v1_configmanagementservice_config_update]
import sys

import google.api_core.exceptions
from google.cloud import datacatalog_lineage_configmanagement_v1


def update_config(project_id: str, location_id: str) -> None:
    """Updates the Data Lineage configuration for a project.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID for the configuration, which must be 'global'.
    """
    client = (
        datacatalog_lineage_configmanagement_v1.ConfigManagementServiceClient()
    )

    try:
        config_name = f"projects/{project_id}/locations/{location_id}/config"
        # Fetch the existing configuration to retrieve the etag required for update.
        existing_config = client.get_config(name=config_name)

        rule = datacatalog_lineage_configmanagement_v1.Config.Ingestion.IngestionRule(
            integration_selector=(
                datacatalog_lineage_configmanagement_v1.Config.Ingestion.IngestionRule.IntegrationSelector(
                    integration=(
                        datacatalog_lineage_configmanagement_v1.Config.Ingestion.IngestionRule.IntegrationSelector.Integration.DATAPROC
                    ),
                )
            ),
            lineage_enablement=(
                datacatalog_lineage_configmanagement_v1.Config.Ingestion.IngestionRule.LineageEnablement(
                    enabled=True,
                )
            ),
        )
        config = datacatalog_lineage_configmanagement_v1.Config(
            name=config_name,
            etag=existing_config.etag,
            ingestion=datacatalog_lineage_configmanagement_v1.Config.Ingestion(
                rules=[rule],
            ),
        )

        response = client.update_config(config=config)
        print(f"Config Name: {response.name}")
        print(f"ETag: {response.etag}")
        print(f"Ingestion Rules Count: {len(response.ingestion.rules)}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update config for project_id={project_id}, location_id={location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END datalineage_v1_configmanagementservice_config_update]