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

// [START privateca_v1_certificateauthorityservice_certificate_create]

import (
	"context"
	"crypto/ecdsa"
	"crypto/elliptic"
	"crypto/rand"
	"crypto/x509"
	"crypto/x509/pkix"
	"encoding/pem"
	"fmt"
	"io"
	"time"

	privateca "cloud.google.com/go/security/privateca/apiv1"
	"cloud.google.com/go/security/privateca/apiv1/privatecapb"
	"google.golang.org/protobuf/types/known/durationpb"
)

// Use the CreateCertificate method.
func createCertificate(ctx context.Context, w io.Writer, projectID string, locationID string, caPoolID string, certificateID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/caPools/%s", projectID, locationID, caPoolID)

	key, err := ecdsa.GenerateKey(elliptic.P256(), rand.Reader)
	if err != nil {
		return fmt.Errorf("generating key for certificate %q in location %q in project %q: %w", certificateID, locationID, projectID, err)
	}

	csrTemplate := &x509.CertificateRequest{
		Subject: pkix.Name{
			CommonName: "example.com",
		},
	}

	csrDER, err := x509.CreateCertificateRequest(rand.Reader, csrTemplate, key)
	if err != nil {
		return fmt.Errorf("generating certificate signing request for certificate %q in location %q in project %q: %w", certificateID, locationID, projectID, err)
	}

	pemCSR := pem.EncodeToMemory(&pem.Block{
		Type:  "CERTIFICATE REQUEST",
		Bytes: csrDER,
	})

	certificate := &privatecapb.Certificate{
		Lifetime: durationpb.New(30 * 24 * time.Hour),
		CertificateConfig: &privatecapb.Certificate_PemCsr{
			PemCsr: string(pemCSR),
		},
	}

	client, err := privateca.NewCertificateAuthorityClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CertificateAuthorityClient: %w", err)
	}
	defer client.Close()

	req := &privatecapb.CreateCertificateRequest{
		Parent:        parent,
		CertificateId: certificateID,
		Certificate:   certificate,
	}

	resp, err := client.CreateCertificate(ctx, req)
	if err != nil {
		return fmt.Errorf("creating certificate %q in location %q in project %q: %w", certificateID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Created certificate: %s\n", resp.GetName())
	return nil
}

// [END privateca_v1_certificateauthorityservice_certificate_create]