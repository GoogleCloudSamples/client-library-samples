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

# [START storage_v2_storagecontrol_intelligencefindingrevisions_list]
import sys

import google.api_core.exceptions
from google.cloud import storage_control_v2


def list_intelligence_finding_revisions(
    project_id: str, location_id: str, intelligence_finding_id: str
) -> None:
    """Lists revisions for an intelligence finding.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region or location where the finding is located (for example, 'global' or 'us-central1').
        intelligence_finding_id: The server-generated ID of the IntelligenceFinding (for example, 'coldline-storage-spike-01').
    """
    client = storage_control_v2.StorageControlClient()

    parent = f"projects/{project_id}/locations/{location_id}/intelligenceFindings/{intelligence_finding_id}"

    request = storage_control_v2.ListIntelligenceFindingRevisionsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_intelligence_finding_revisions(request=request)
        found = False
        for revision in page_result:
            found = True
            print(f"Revision ID: {revision.name}")
            if revision.create_time:
                print(f"Creation Date: {revision.create_time}")
        if not found:
            print("No intelligence finding revisions found.")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to list intelligence finding revisions for "
            f"project_id={project_id} location_id={location_id} "
            f"intelligence_finding_id={intelligence_finding_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END storage_v2_storagecontrol_intelligencefindingrevisions_list]