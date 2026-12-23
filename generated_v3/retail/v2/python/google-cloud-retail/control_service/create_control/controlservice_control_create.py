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

# [START retail_v2_controlservice_control_create]
import sys

import google.api_core.exceptions
from google.cloud import retail_v2


def create_control(
    location_id: str, catalog_id: str, control_id: str, project_id: str
) -> None:
    """Creates a serving control for a Retail catalog.

    Args:
        location_id: Google Cloud location where the catalog is hosted (typically 'global').
        catalog_id: ID of the Retail catalog (for example, 'default_catalog').
        control_id: Unique ID for the control being created.
        project_id: Google Cloud project ID.
    """
    client = retail_v2.ControlServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"

    condition = retail_v2.Condition(
        query_terms=[retail_v2.Condition.QueryTerm(value="shoes")]
    )
    boost_action = retail_v2.Rule.BoostAction(
        boost=0.5,
        products_filter='brands: ANY("example-brand")',
    )
    rule = retail_v2.Rule(
        condition=condition,
        boost_action=boost_action,
    )
    control = retail_v2.Control(
        display_name="Sample Control",
        solution_types=[retail_v2.SolutionType.SOLUTION_TYPE_SEARCH],
        rule=rule,
    )

    try:
        response = client.create_control(
            parent=parent,
            control=control,
            control_id=control_id,
        )
        print(f"Created control: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the control ID is unique or update the existing control: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateControl request failed for control {control_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END retail_v2_controlservice_control_create]