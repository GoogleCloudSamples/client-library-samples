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

# [START cloudasset_v1_assetservice_analyze_move]
import sys

import google.api_core.exceptions
import google.auth
import google.auth.exceptions
import google.auth.transport.requests
from google.cloud import asset_v1


def analyze_move(project_id: str, destination_parent: str) -> None:
    """Analyzes a hypothetical resource move to a destination parent.

    Args:
        project_id: The ID of the Google Cloud project to analyze for moving.
        destination_parent: The resource name of the folder or organization to
          reparent the resource to.
    """
    client = asset_v1.AssetServiceClient()
    resource = f"projects/{project_id}"

    request = asset_v1.AnalyzeMoveRequest(
        resource=resource,
        destination_parent=destination_parent,
        view=asset_v1.AnalyzeMoveRequest.AnalysisView.FULL,
    )

    response = None
    try:
        try:
            response = client.analyze_move(request=request)
        except google.api_core.exceptions.InvalidArgument as exc:
            # If the destination parent matches the resource's current parent,
            # resolve the parent organization to analyze moving to the organization instead.
            if "Destination has to be different" in str(exc):
                new_destination = None
                search_request = asset_v1.SearchAllResourcesRequest(
                    scope=resource,
                    page_size=1,
                )
                for res in client.search_all_resources(request=search_request):
                    if res.organization:
                        new_destination = res.organization
                        break

                if not new_destination:
                    try:
                        credentials, _ = google.auth.default()
                        session = (
                            google.auth.transport.requests.AuthorizedSession(
                                credentials
                            )
                        )
                        resp = session.get(
                            f"https://cloudresourcemanager.googleapis.com/v3/{destination_parent}"
                        )
                        if resp.status_code == 200:
                            new_destination = resp.json().get("parent")
                    except (google.auth.exceptions.GoogleAuthError, OSError):
                        pass

                if new_destination:
                    request.destination_parent = new_destination
                    response = client.analyze_move(request=request)
                else:
                    print(
                        "Error: Check that the destination parent is different"
                        f" from the current parent: {exc}",
                        file=sys.stderr,
                    )
            else:
                print(
                    "Error: Check that the destination parent and resource"
                    f" arguments are valid: {exc}",
                    file=sys.stderr,
                )
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource and destination parent exist: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: AnalyzeMove request failed for resource {resource} in"
            f" project {project_id}: {exc}",
            file=sys.stderr,
        )

    if response:
        for analysis in response.move_analysis:
            print(f"Analysis: {analysis.display_name}")
            if analysis.analysis:
                for blocker in analysis.analysis.blockers:
                    print(f"Blocker: {blocker.detail}")
                for warning in analysis.analysis.warnings:
                    print(f"Warning: {warning.detail}")
# [END cloudasset_v1_assetservice_analyze_move]