// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START appengine_v1_authorizedcertificates_authorizedcertificates_list]

import (
	"context"
	"fmt"
	"io"

	appengine "cloud.google.com/go/appengine/apiv1"
	"cloud.google.com/go/appengine/apiv1/appenginepb"
	"google.golang.org/api/iterator"
)

// listAuthorizedCertificates lists SSL certificates authorized for an App Engine application.
func listAuthorizedCertificates(ctx context.Context, w io.Writer, projectID string) error {
	parent := fmt.Sprintf("apps/%s", projectID)

	client, err := appengine.NewAuthorizedCertificatesClient(ctx)
	if err != nil {
		return fmt.Errorf("creating authorized certificates client: %w", err)
	}
	defer client.Close()

	req := &appenginepb.ListAuthorizedCertificatesRequest{
		Parent: parent,
	}

	it := client.ListAuthorizedCertificates(ctx, req)
	var count int
	for {
		cert, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing authorized certificates for project %q: %w", projectID, err)
		}
		count++
		fmt.Fprintf(w, "Certificate: %s (DisplayName: %s)\n", cert.GetName(), cert.GetDisplayName())
	}

	if count == 0 {
		fmt.Fprintln(w, "No authorized certificates found.")
	}

	return nil
}

// [END appengine_v1_authorizedcertificates_authorizedcertificates_list]